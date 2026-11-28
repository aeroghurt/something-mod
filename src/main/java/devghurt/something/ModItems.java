package devghurt.something;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.registry.CompostableRegistry;
import net.fabricmc.fabric.api.registry.FuelValueEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
//import net.minecraft.world.item.component.Compostable;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.function.Function;

public class ModItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Main.id("creative_tab")
    );

    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .title(Component.translatable("creativeTab.Main"))
            .displayItems((_, output) -> {
                output.accept(ModItems.SUSPICIOUS_SUBSTANCE);
                output.accept(ModItems.POISONOUS_APPLE);
                output.accept(ModItems.QUARK_GLUON_PLASMA);
            })
            .build();

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> creativeTab.accept(ModItems.SUSPICIOUS_SUBSTANCE));

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);

        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(ModItems.QUARK_GLUON_PLASMA, 120 * 20);
        });

        CreativeModeTabEvents.modifyOutputEvent(CUSTOM_CREATIVE_TAB_KEY).register(creativeTab -> {
            creativeTab.accept(ModItems.QUARK_GLUON_PLASMA);
        });

//        CreativeModeTabEvents.modifyOutputEvent(CUSTOM_CREATIVE_TAB_KEY).register(creativeTab -> {
//            creativeTab.accept(ModItems.BONE_MARROW);
//        });
//
//        DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
//            modifyContext.modify(ModItems.BONE_MARROW, (builder, provider, item) -> builder.set(DataComponents.COMPOSTABLE,
//                    new Compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)));
//        });
    }

    public static final Consumable POISON_FOOD_CONSUMABLE_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.POISON, 6 * 20, 1), 1.0f))
            .build();

    public static final FoodProperties POISON_FOOD_COMPONENT = new FoodProperties.Builder()
            .alwaysEdible()
            .build();

    public static final Item SUSPICIOUS_SUBSTANCE = register(
            ModItemIds.SUSPICIOUS_SUBSTANCE,
            Item::new,
            new Item.Properties()
    );

    public static final Item POISONOUS_APPLE = register(
            ModItemIds.POISONOUS_APPLE,
            Item::new,
            new Item.Properties().food(POISON_FOOD_COMPONENT, POISON_FOOD_CONSUMABLE_COMPONENT)
    );

    public static final Item QUARK_GLUON_PLASMA = register(
            ModItemIds.QUARK_GLUON_PLASMA,
            Item::new,
            new Item.Properties()
    );

//    public static final Item BONE_MARROW = register(
//            ModItemIds.BONE_MARROW,
//            Item::new,
//            new Item.Properties()
//                    .compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
//    );

    public static final Holder<Potion> TATER_POTION =
            Registry.registerForHolder(
                    BuiltInRegistries.POTION,
                    ModPotionIds.TATER_POTION,
                    new Potion("tater",
                            new MobEffectInstance(
                                    MobEffects.SATURATION,
                                    3600,
                                    0
                            )
                    )
            );
}
