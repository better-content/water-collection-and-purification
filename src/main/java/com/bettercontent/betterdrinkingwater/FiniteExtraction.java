package com.bettercontent.betterdrinkingwater;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

/** Pack opt-in shared with Better Compat Fixes. Standalone collector rules are unchanged. */
public final class FiniteExtraction {
    private static final TagKey<Fluid> FINITE = TagKey.create(Registries.FLUID,
            ResourceLocation.fromNamespaceAndPath("better_content", "finite_extraction"));

    private FiniteExtraction() {}

    public static boolean enabled() { return Fluids.WATER.is(FINITE); }

    public static void bottleFilled(ServerLevel level, BlockPos pos) {
        if (!enabled()) return;
        var state = level.getBlockState(pos);
        // Use the block's own pickup path so waterlogged blocks aren't deleted.
        if (state.getFluidState().is(Fluids.WATER) && state.getBlock() instanceof BucketPickup pickup
                && level.random.nextInt(10) == 0) {
            pickup.pickupBlock(level, pos, state);
        }
    }
}
