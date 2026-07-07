package net.architektum.ench_enh.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.architektum.ench_enh.EnchancementEnhancement;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/*
 * based on a mixin created by moriya shine
 *
 *
 */

@Mixin(Entity.class)
public class HoneyTrailModifierMixin {

    @ModifyReturnValue(method = "getBlockSpeedFactor", at = @At("RETURN"))
    private float enchancementEnhancement$modifySpeed(float original) {
        float modifer = 0.8f;
        return EnchancementEnhancement.isHoneySpot((Entity) (Object)this) ? original * modifer : original ;
    }



}
