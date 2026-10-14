package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalEliminationScoreWorkflows {
    private GlobalEliminationScoreWorkflows() {}

    public static GlobalEliminationScoreCoordinator newGlobalEliminationScoreCoordinator(GlobalEliminationScoreStore store, Clock clock) {
        return new GlobalEliminationScoreCoordinator(
                store,
                GlobalEliminationScoreRules.defaultGlobalEliminationScoreValidator(),
                clock,
                new ArrayList<>(),
                GlobalEliminationScoreEngines.defaultGlobalEliminationScoreEngine());
    }
}
