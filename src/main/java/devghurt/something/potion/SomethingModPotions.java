package devghurt.something.potion;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;

public class SomethingModPotions implements ModInitializer {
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

    @Override
    public void onInitialize() {

    }
}
