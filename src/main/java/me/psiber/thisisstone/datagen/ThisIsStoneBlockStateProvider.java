package me.psiber.thisisstone.datagen;

import me.psiber.thisisstone.ThisIsStoneMod;
import me.psiber.thisisstone.init.ThisIsStoneModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ThisIsStoneBlockStateProvider extends BlockStateProvider {
    public ThisIsStoneBlockStateProvider(PackOutput output, ExistingFileHelper files) {
        super(output, ThisIsStoneMod.MODID, files);
    }

    @Override
    protected void registerStatesAndModels() {
        var texture = modLoc("block/polished_breccia");

        stairsBlock(ThisIsStoneModBlocks.POLISHED_BRECCIA_STAIRS.get(), texture);
        slabBlock(ThisIsStoneModBlocks.POLISHED_BRECCIA_SLAB.get(),
                modLoc("block/polished_breccia"), texture);
        wallBlock(ThisIsStoneModBlocks.POLISHED_BRECCIA_WALL.get(), texture);

        itemModels().withExistingParent("polished_breccia_stairs",
                modLoc("block/polished_breccia_stairs"));
        itemModels().withExistingParent("polished_breccia_slab",
                modLoc("block/polished_breccia_slab"));
        models().wallInventory("polished_breccia_wall_inventory", texture);
        itemModels().withExistingParent("polished_breccia_wall",
                modLoc("block/polished_breccia_wall_inventory"));

        simpleBlockWithItem(ThisIsStoneModBlocks.CHISELED_QUARTZITE.get(),
                models().cubeAll("chiseled_quartzite", modLoc("block/chiseled_quartzite")));

        axisBlock(ThisIsStoneModBlocks.QUARTZITE_PILLAR.get(),
                modLoc("block/quartzite_pillar_side"),
                modLoc("block/quartzite_pillar_top"));
        itemModels().withExistingParent( "quartzite_pillar", modLoc("block/quartzite_pillar"));
    }
}
