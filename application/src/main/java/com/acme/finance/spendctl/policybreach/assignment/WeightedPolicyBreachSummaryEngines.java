package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPolicyBreachSummaryEngines {
    private WeightedPolicyBreachSummaryEngines() {}

    public static WeightedPolicyBreachSummaryEngine defaultWeightedPolicyBreachSummaryEngine() {
        return new WeightedPolicyBreachSummaryEngine(
                new ArrayList<>(List.of(
                        new TitleWeightedPolicyBreachSummaryAdjuster(
                                new HashMap<>(Map.of("online", 1.25, "retail", 0.86, "south", 1.28))),
                        new WeightedPolicyBreachSummaryBatchSizeOffsetAdjuster(0.98),
                        new TieredWeightedPolicyBreachSummaryAdjuster(
                                new ArrayList<>(List.of(1940.0, 4552.0, 5230.0, 7519.0)),
                                new ArrayList<>(List.of(1.14, 0.81, 1.18, 0.86))))),
                new ArrayList<>(),
                0.8,
                43005.3);
    }
}
