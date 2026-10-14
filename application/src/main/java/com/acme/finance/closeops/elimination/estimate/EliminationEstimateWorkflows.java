package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationEstimateWorkflows {
    private EliminationEstimateWorkflows() {}

    public static EliminationEstimateCoordinator newEliminationEstimateCoordinator(EliminationEstimateStore store, Clock clock) {
        return new EliminationEstimateCoordinator(
                store,
                EliminationEstimateRules.defaultEliminationEstimateValidator(),
                clock,
                new ArrayList<>(),
                EliminationEstimateEngines.defaultEliminationEstimateEngine());
    }
}
