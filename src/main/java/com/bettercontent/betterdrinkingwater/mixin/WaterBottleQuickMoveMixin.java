package com.bettercontent.betterdrinkingwater.mixin;

import com.bettercontent.betterdrinkingwater.WaterBottleCurio;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ghen.thirst.content.purity.WaterPurity;
import java.util.Map;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import top.theillusivec4.curios.api.type.ISlotType;
import top.theillusivec4.curios.common.inventory.container.CuriosContainer;
import top.theillusivec4.curios.common.inventory.container.CuriosContainerV2;

/** Skip Curios' auto-equip branch, not manual placement or the normal inventory/hotbar transfer. */
@Mixin(value = {CuriosContainer.class, CuriosContainerV2.class}, remap = false)
public abstract class WaterBottleQuickMoveMixin {
    @WrapOperation(method = {"quickMoveStack", "m_7648_"}, at = @At(value = "INVOKE",
            target = "Ltop/theillusivec4/curios/api/CuriosApi;getItemStackSlots(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;)Ljava/util/Map;"))
    private Map<String, ISlotType> waterSurvival$quickMoveSlots(ItemStack stack, Level level,
                                                              Operation<Map<String, ISlotType>> original) {
        if (WaterBottleCurio.isWaterBottle(stack)
                && (!WaterPurity.hasPurity(stack) || WaterPurity.getPurity(stack) != WaterPurity.MAX_PURITY)) {
            return Map.of();
        }
        return original.call(stack, level);
    }
}
