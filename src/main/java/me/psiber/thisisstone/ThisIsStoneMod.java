package me.psiber.thisisstone;

import me.psiber.thisisstone.datagen.ThisIsStoneBlockStateProvider;
import me.psiber.thisisstone.datagen.ThisIsStoneBlockTagsProvider;
import me.psiber.thisisstone.init.ThisIsStoneModBlocks;
import me.psiber.thisisstone.init.ThisIsStoneModFeatures;
import me.psiber.thisisstone.init.ThisIsStoneModItems;
import me.psiber.thisisstone.init.ThisIsStoneModTabs;
import net.minecraft.data.DataGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(ThisIsStoneMod.MODID)
public class ThisIsStoneMod {
   public static final String MODID = "this_is_stone";

   public ThisIsStoneMod(IEventBus modEventBus) {
      ThisIsStoneModBlocks.REGISTRY.register(modEventBus);
      ThisIsStoneModFeatures.REGISTRY.register(modEventBus);
      ThisIsStoneModItems.REGISTRY.register(modEventBus);
      ThisIsStoneModTabs.REGISTRY.register(modEventBus);
      modEventBus.addListener(this::gatherData);

   }

   // Datagen for blockstates and tags
   private void gatherData(GatherDataEvent event) {
      DataGenerator generator = event.getGenerator();

      // Blockstates
      generator.addProvider(
         event.includeClient(),
         new ThisIsStoneBlockStateProvider(
            generator.getPackOutput(),
            event.getExistingFileHelper()
         )
      );

      // Tags
      generator.addProvider(
        event.includeServer(),
        new ThisIsStoneBlockTagsProvider(
                generator.getPackOutput(),
                event.getLookupProvider(),
                event.getExistingFileHelper()
        )
      );
   }
}