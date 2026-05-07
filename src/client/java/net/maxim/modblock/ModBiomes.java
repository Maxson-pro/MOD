package net.maxim.modblock;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes {
    // ID должен совпадать с названием JSON файла
    public static final ResourceKey<Biome> BLACK_VOID_KEY = ResourceKey.create(Registries.BIOME,
            new ResourceLocation("modblock", "black_concrete_biome"));
}
