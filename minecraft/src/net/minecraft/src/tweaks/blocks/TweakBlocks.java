package net.minecraft.src.tweaks.blocks;

import net.minecraft.src.Block;

public class TweakBlocks {
    public static final Block dirt_grained = (new BlockDirtGrained(97, 77)).setHardness(0.6F)
            .setStepSound(Block.soundGravelFootstep)
            .setBlockName("dirt_grained");

}
