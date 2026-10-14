package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedConsolidationEstimateEngines {
    private WeightedConsolidationEstimateEngines() {}

    public static WeightedConsolidationEstimateEngine defaultWeightedConsolidationEstimateEngine(Registry flags) {
        return new WeightedConsolidationEstimateEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedConsolidationEstimateAdjuster(flags, "weighted-consolidation-estimate-tiered", -3.9),
                        new MinimumWeightedConsolidationEstimateAdjuster(40.2),
                        new WeightedConsolidationEstimatePriorityOffsetAdjuster(0.06),
                        new CapWeightedConsolidationEstimateAdjuster(37783.0),
                        new LabelWeightedConsolidationEstimateAdjuster(
                                new HashMap<>(Map.of("central", 1.21, "retail", 1.3, "east", 0.75))),
                        new PercentWeightedConsolidationEstimateAdjuster(10.7))),
                new ArrayList<>(),
                4.4,
                44445.3);
    }
}
