package dev.anvilcraft.rg.survival;

import com.mojang.logging.LogUtils;
import dev.anvilcraft.rg.RollingGate;
import org.slf4j.Logger;

final class MekanismAdditionsRulesRegistrar {
    private static final Logger LOGGER = LogUtils.getLogger();

    private MekanismAdditionsRulesRegistrar() {
    }

    static void register() {
        try {
            RollingGate.SERVER_RULE_MANAGER.register(MekanismAdditionsServerRules.class, SurvivalPlusPlus.MOD_ID);
        } catch (Throwable t) {
            LOGGER.warn("Failed to register mekanism additions rules to RollingGate, they are skipped.", t);
        }
    }
}
