package net.maxim.modblock;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;

public class ModSurfaceRules {
    private static final SurfaceRules.RuleSource BLACK_CONCRETE = SurfaceRules.state(Blocks.BLACK_CONCRETE.defaultBlockState());

    public static SurfaceRules.RuleSource makeRules() {
        return SurfaceRules.sequence(
                // Если мы находимся в нашем биоме — ставим бетон вместо травы/земли
                SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.BLACK_VOID_KEY),
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, BLACK_CONCRETE)),
                SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.BLACK_VOID_KEY),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, BLACK_CONCRETE))
        );
    }
}
