package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachMetricEngines {
    private WeightedPolicyBreachMetricEngines() {}

    public static WeightedPolicyBreachMetricEngine defaultWeightedPolicyBreachMetricEngine(Registry flags) {
        return new WeightedPolicyBreachMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedPolicyBreachMetricAdjuster(5.0),
                        new FlaggedWeightedPolicyBreachMetricAdjuster(flags, "weighted-policy-breach-metric-legacy", -4.4),
                        new MinimumWeightedPolicyBreachMetricAdjuster(13.4),
                        new TieredWeightedPolicyBreachMetricAdjuster(
                                new ArrayList<>(List.of(4466.0, 5488.0)),
                                new ArrayList<>(List.of(0.82, 1.13))),
                        new WeightedPolicyBreachMetricRateOffsetAdjuster(0.15))),
                new ArrayList<>(),
                1.8,
                92640.1);
    }
}
