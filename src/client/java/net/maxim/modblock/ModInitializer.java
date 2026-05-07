package net.maxim.modblock;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

public class ModBlock implements ModInitializer {
    public static final String MOD_ID = "modblock";

    @Override
    public void onInitialize() {
        // Регистрируем наш регион TerraBlender
        // "overworld" — это просто имя, а 2 — это вес (частота появления биома)
        Regions.register(new ModTerraBlender(new ResourceLocation(MOD_ID, "overworld"), 2));

        // Регистрируем правила поверхности (чтобы вместо травы был бетон)
        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, MOD_ID, ModSurfaceRules.makeRules());

        System.out.println("ModBlock инициализирован!");
    }
}