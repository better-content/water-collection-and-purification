package com.bettercontent.betterdrinkingwater.mixin;

import com.bettercontent.betterdrinkingwater.FiniteExtraction;
import net.minecraft.core.BlockSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.DispenserBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.core.dispenser.DispenseItemBehavior$24", remap = false)
public abstract class WaterDispenserExtractionMixin {
    @Inject(method = {"takeLiquid", "m_123446_"}, at = @At("RETURN"))
    private void waterSurvival$dispensedBottle(BlockSource dispenser, ItemStack input, ItemStack filled,
            CallbackInfoReturnable<ItemStack> cir) {
        if (filled.is(Items.POTION)) {
            var facing = dispenser.getBlockState().getValue(DispenserBlock.FACING);
            FiniteExtraction.bottleFilled(dispenser.getLevel(), dispenser.getPos().relative(facing));
        }
    }
}
