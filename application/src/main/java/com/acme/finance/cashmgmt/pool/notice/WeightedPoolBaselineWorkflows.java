package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedPoolBaselineWorkflows {
    private WeightedPoolBaselineWorkflows() {}

    public static WeightedPoolBaselineService newWeightedPoolBaselineService(WeightedPoolBaselineStore store, Clock clock) {
        return new WeightedPoolBaselineService(
                store,
                WeightedPoolBaselineRules.defaultWeightedPoolBaselineValidator(),
                clock,
                new ArrayList<>(),
                WeightedPoolBaselineEngines.defaultWeightedPoolBaselineEngine());
    }
}
