package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedEliminationVarianceWorkflows {
    private WeightedEliminationVarianceWorkflows() {}

    public static WeightedEliminationVarianceCoordinator newWeightedEliminationVarianceCoordinator(WeightedEliminationVarianceStore store, Clock clock) {
        return new WeightedEliminationVarianceCoordinator(
                store,
                WeightedEliminationVarianceRules.defaultWeightedEliminationVarianceValidator(),
                clock,
                new ArrayList<>(),
                WeightedEliminationVarianceEngines.defaultWeightedEliminationVarianceEngine());
    }
}
