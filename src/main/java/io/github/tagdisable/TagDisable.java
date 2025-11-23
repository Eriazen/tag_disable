package io.github.tagdisable;

import io.github.tagdisable.config.ModConfigHolder;
import io.github.tagdisable.handler.DisableHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("tagdisable")
public class TagDisable {
    public static  final String MODID = "tagdisable";

    public TagDisable() {

        net.minecraftforge.fml.ModLoadingContext.get().registerConfig(
                ModConfig.Type.COMMON,
                ModConfigHolder.COMMON_SPEC
        );

        FMLJavaModLoadingContext.get().getModEventBus().register(this);

        MinecraftForge.EVENT_BUS.register(DisableHandler.class);
    }

    @SubscribeEvent
    public void onConfigLoad(ModConfigEvent event) {
        if (event.getConfig().getSpec() == ModConfigHolder.COMMON_SPEC) {
            DisableHandler.loadConfigCache();
        }
    }
}
