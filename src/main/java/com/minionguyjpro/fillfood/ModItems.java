package com.minionguyjpro.fillfood;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class ModItems {
    public static final Map<String, Item> REGISTERED_ITEMS = new HashMap<>();

    public record FoodEntry(
            String name,
            int nutrition,
            float saturation,
            boolean alwaysEdible,
            MobEffectInstance effect,
            Float effectChance
    ) {}

    public static final List<FoodEntry> FOODS = List.of(
            new FoodEntry(
                    "banana",
                    4,
                    0.3f,
                    true,
                    new MobEffectInstance(MobEffects.REGENERATION, 5 * 20, 0),
                    1.0f
            ),
            new FoodEntry(
                    "oreo_cookie",
                    2,
                    0.15f,
                    true,
                    null,
                    null
            )
    );

    public static void initialize() {
        for (FoodEntry entry : FOODS) {
            registerFood(entry);
        }
    }

    public static void registerFood(FoodEntry entry) {
        // Build FoodProperties
        FoodProperties.Builder foodBuilder = new FoodProperties.Builder()
                .nutrition(entry.nutrition())
                .saturationModifier(entry.saturation());

        if (entry.alwaysEdible()) {
            foodBuilder.alwaysEdible();
        }

        FoodProperties food = foodBuilder.build();

        // Build consumable
        Consumable.Builder consumableBuilder = Consumables.defaultFood();

        if (entry.effect() != null && entry.effectChance() != null) {
            consumableBuilder.onConsume(
                    new ApplyStatusEffectsConsumeEffect(entry.effect(), entry.effectChance())
            );
        }

        Consumable consumable = consumableBuilder.build();

        // Register item
        register(
                entry.name(),
                Item::new,
                new Item.Properties().food(food, consumable)
        );
    }

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(FillFood.MOD_ID, name)
        );

        // Create the item instance
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        REGISTERED_ITEMS.put(name, item);

        return item;
    }

}
