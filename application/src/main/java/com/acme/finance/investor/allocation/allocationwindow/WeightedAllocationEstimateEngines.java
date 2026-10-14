package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAllocationEstimateEngines {
    private WeightedAllocationEstimateEngines() {}

    public static WeightedAllocationEstimateEngine defaultWeightedAllocationEstimateEngine(Registry flags) {
        return new WeightedAllocationEstimateEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedAllocationEstimateAdjuster(flags, "weighted-allocation-estimate-tiered", 3.1),
                        new TieredWeightedAllocationEstimateAdjuster(
                                new ArrayList<>(List.of(891.0, 1038.0, 1495.0, 3402.0)),
                                new ArrayList<>(List.of(0.81, 0.86, 1.07, 1.1))),
                        new CapWeightedAllocationEstimateAdjuster(38080.0),
                        new MinimumWeightedAllocationEstimateAdjuster(33.0),
                        new PercentWeightedAllocationEstimateAdjuster(3.5),
                        new LabelWeightedAllocationEstimateAdjuster(new HashMap<>(Map.of("west", 0.93, "retail", 1.11))))),
                new ArrayList<>(),
                0.8,
                82124.5);
    }
}
