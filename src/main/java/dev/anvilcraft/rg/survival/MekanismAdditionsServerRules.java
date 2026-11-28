package dev.anvilcraft.rg.survival;

import dev.anvilcraft.rg.RollingGateCategories;
import dev.anvilcraft.rg.api.Rule;

public class MekanismAdditionsServerRules {
    // 禁止苦力怕宝宝破坏
    @Rule(
        categories = {
            SurvivalPlusPlus.MOD_ID,
            RollingGateCategories.SURVIVAL
        }
    )
    public static boolean antiBabyCreeperGriefing = false;

    // 禁止末影人宝宝破坏
    @Rule(
        categories = {
            SurvivalPlusPlus.MOD_ID,
            RollingGateCategories.SURVIVAL
        }
    )
    public static boolean antiBabyEndermanGriefing = false;
}
