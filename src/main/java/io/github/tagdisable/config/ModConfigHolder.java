package io.github.tagdisable.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class ModConfigHolder {

    public static final ForgeConfigSpec COMMON_SPEC;
    public static final CommonConfig COMMON;

    static {
        ForgeConfigSpec.Builder COMMON_BUILDER = new ForgeConfigSpec.Builder();
        COMMON = new CommonConfig(COMMON_BUILDER);
        COMMON_SPEC = COMMON_BUILDER.build();
    }

    public static class CommonConfig {

        public final ForgeConfigSpec.ConfigValue<List<? extends String>> disabledToolTags;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> disabledArmorTags;

        public CommonConfig(ForgeConfigSpec.Builder builder) {
            builder.push("disable_tags");

            disabledToolTags = builder
                    .comment("List of tool tag IDs whose items are completely disabled")
                    .defineListAllowEmpty(
                            List.of("disabled_item_tags"),
                            () -> List.of("examplemod:disabled_items"),
                            o -> o instanceof String
                    );

            disabledArmorTags = builder
                    .comment("List of armor tag IDs designating armor that cannot be equipped")
                    .defineListAllowEmpty(
                            List.of("disabled_armor_tags"),
                            () -> List.of("examplemod:disabled_armor"),
                            o -> o instanceof String
                    );

            builder.pop();
        }
    }
}
