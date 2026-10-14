package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedSweepVarianceWorkflows {
    private WeightedSweepVarianceWorkflows() {}

    public static WeightedSweepVarianceService newWeightedSweepVarianceService(WeightedSweepVarianceStore store, Clock clock) {
        return new WeightedSweepVarianceService(
                store,
                WeightedSweepVarianceRules.defaultWeightedSweepVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
