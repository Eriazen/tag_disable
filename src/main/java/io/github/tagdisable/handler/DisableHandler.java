package io.github.tagdisable.handler;

import io.github.tagdisable.config.ModConfigHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

public class DisableHandler {

    private static List<TagKey<Item>> cachedToolTags = new ArrayList<>();
    private static List<TagKey<Item>> cachedArmorTags = new ArrayList<>();

    private static boolean isInAny(ItemStack stack, List<TagKey<Item>> tags) {
        for (TagKey<Item> tag : tags) {
            if (stack.is(tag)) return true;
        }
        return false;
    }

    public static void loadConfigCache() {
        cachedToolTags.clear();
        cachedArmorTags.clear();

        for (String id : ModConfigHolder.COMMON.disabledToolTags.get()) {
            cachedToolTags.add(TagKey.create(Registries.ITEM, new ResourceLocation(id)));
        }

        for (String id : ModConfigHolder.COMMON.disabledArmorTags.get()) {
            cachedArmorTags.add(TagKey.create(Registries.ITEM, new ResourceLocation(id)));
        }
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide()) {
            return;
        }

        ItemStack stack = event.getItemStack();

        if (isInAny(stack, cachedToolTags)) {
            event.setCanceled(true);
            return;
        }
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (isInAny(event.getItemStack(), cachedToolTags)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (isInAny(event.getItemStack(), cachedToolTags)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (isInAny(event.getItemStack(), cachedToolTags)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onAttack(AttackEntityEvent event) {
        if (isInAny(event.getEntity().getMainHandItem(), cachedToolTags)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        LivingEntity entity = event.getEntity();
        ItemStack newItem = event.getTo();

        if (entity.level().isClientSide()) {
            return;
        }

        if (!newItem.isEmpty() && newItem.getItem() instanceof ArmorItem && isInAny(newItem, cachedArmorTags)) {
            EquipmentSlot slot = event.getSlot();

            entity.setItemSlot(slot, ItemStack.EMPTY);

            if (entity instanceof Player player) {
                if (!player.getInventory().add(newItem.copy())) {
                    player.drop(newItem, false);
                }
            }
            newItem.setCount(0);
        }
    }
}
