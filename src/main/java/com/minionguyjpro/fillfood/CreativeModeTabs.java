package com.minionguyjpro.fillfood;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component; // For Component.translatable
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;


public class CreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath(FillFood.MOD_ID, "creative_tab")
    );
    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricItemGroup.builder()
            .icon(() -> ModItems.REGISTERED_ITEMS.values().stream()
                    .findFirst()
                    .map(ItemStack::new)
                    .orElse(ItemStack.EMPTY))
            .title(Component.translatable("itemGroup" + "." + FillFood.MOD_ID))
            .displayItems((params, output) -> {
                ModItems.REGISTERED_ITEMS.values().forEach(output::accept);
            })
            .build();
}