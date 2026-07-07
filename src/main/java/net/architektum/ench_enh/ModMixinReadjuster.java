package net.architektum.ench_enh;

import com.bawnorton.mixinsquared.adjuster.tools.AdjustableAnnotationNode;
import com.bawnorton.mixinsquared.api.MixinAnnotationAdjuster;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.MethodNode;

import java.util.List;

public class ModMixinReadjuster implements MixinAnnotationAdjuster {
    @Override
    public @Nullable AdjustableAnnotationNode adjust(List<String> targetClassNames, String mixinClassName, MethodNode handlerNode, AdjustableAnnotationNode annotationNode) {
        if (!mixinClassName.equals("moriyashiine.enchancement.mixin.enchantmenteffectcomponenttype.honeytrail")
                && !annotationNode.is(WrapOperation.class)) {
            if (handlerNode.name != null && (handlerNode.name.equals("enchancement$honeyTrailJump") || handlerNode.name.equals("enchancement$honeyTrail"))) {
                return null;
            }
            return annotationNode;
        } else {
            return annotationNode;
        }

    }
}
