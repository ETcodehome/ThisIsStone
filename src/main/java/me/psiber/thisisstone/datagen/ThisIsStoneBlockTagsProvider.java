package me.psiber.thisisstone.datagen;

import java.util.concurrent.CompletableFuture;

import me.psiber.thisisstone.ThisIsStoneMod;
import me.psiber.thisisstone.init.ThisIsStoneModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ThisIsStoneBlockTagsProvider extends BlockTagsProvider {
    public ThisIsStoneBlockTagsProvider(
        PackOutput output,
        CompletableFuture<HolderLookup.Provider> lookupProvider,
        ExistingFileHelper existingFileHelper
    ) {
        super(output, lookupProvider, ThisIsStoneMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider lookupProvider) {
        tag(BlockTags.WALLS)
            .add(ThisIsStoneModBlocks.POLISHED_BRECCIA_WALL.get());
    }
}