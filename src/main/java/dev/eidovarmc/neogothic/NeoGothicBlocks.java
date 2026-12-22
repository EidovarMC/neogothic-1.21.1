package dev.eidovarmc.neogothic;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.swing.*;

public class NeoGothicBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NeoGothic.MODID);

    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock(
            "example_block",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
    );

    public static final DeferredBlock<Block> EXAMPLE_BLOCK2 = BLOCKS.registerSimpleBlock(
            "example_block2",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
    );

    public static final DeferredBlock<WallBlock> EXAMPLE_WALL_BLOCK = BLOCKS.registerBlock(
            "example_wall_block",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE_WALL)
    );


    public static final DeferredBlock<StairBlock> EXAMPLE_STAIRS_BLOCK = BLOCKS.register(
            "example_stairs_block",
            () -> new StairBlock(
                    Blocks.COBBLESTONE.defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE_STAIRS)
            )
    );

    public static final DeferredBlock<SlabBlock> EXAMPLE_SLAB_BLOCK = BLOCKS.registerBlock(
            "example_slab_block",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE_SLAB)
    );
}
