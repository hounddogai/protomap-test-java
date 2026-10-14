package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedConsolidationEstimateWorkflows {
    private WeightedConsolidationEstimateWorkflows() {}

    public static WeightedConsolidationEstimateDesk newWeightedConsolidationEstimateDesk(WeightedConsolidationEstimateStore store, Clock clock, Registry flags) {
        return new WeightedConsolidationEstimateDesk(
                store,
                WeightedConsolidationEstimateRules.defaultWeightedConsolidationEstimateValidator(),
                clock,
                new ArrayList<>(),
                WeightedConsolidationEstimateEngines.defaultWeightedConsolidationEstimateEngine(flags));
    }
}
