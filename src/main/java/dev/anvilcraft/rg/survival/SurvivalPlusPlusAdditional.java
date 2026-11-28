package dev.anvilcraft.rg.survival;

import dev.anvilcraft.rg.api.RGAdditional;
import dev.anvilcraft.rg.api.server.ServerRGRuleManager;
import net.neoforged.fml.ModList;
import org.jetbrains.annotations.NotNull;

public class SurvivalPlusPlusAdditional implements RGAdditional {
    @Override
    public void loadServerRules(@NotNull ServerRGRuleManager manager) {
        if (ModList.get().isLoaded("mekanismadditions")) {
            manager.register(MekanismAdditionsServerRules.class, SurvivalPlusPlus.MOD_ID);
        }
    }
}
