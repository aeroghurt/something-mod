package devghurt.something.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class SomethingModBrewingProvider extends FabricRecipeProvider {
    public SomethingModBrewingProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                FabricBrewingProvider brewingProvider = new FabricBrewingProvider(output) {
                    @Override
                    protected void buildMixes() {
                        buildMix(
                                Potions.WATER,
                                Items.POTATO,
                                SomethingModPotions.TATER_POTION
                        );
                    }
                };
                brewingProvider.buildRecipes();
            }
        };
    }
}
