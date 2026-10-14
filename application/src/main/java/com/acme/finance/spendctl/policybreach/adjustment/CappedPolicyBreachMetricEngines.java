package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedPolicyBreachMetricEngines {
    private CappedPolicyBreachMetricEngines() {}

    public static CappedPolicyBreachMetricEngine defaultCappedPolicyBreachMetricEngine(Registry flags) {
        return new CappedPolicyBreachMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedPolicyBreachMetricAdjuster(0.05),
                        new CapCappedPolicyBreachMetricAdjuster(25094.0),
                        new CappedPolicyBreachMetricTenorDaysOffsetAdjuster(0.06),
                        new FlaggedCappedPolicyBreachMetricAdjuster(flags, "capped-policy-breach-metric-default", 5.0))),
                new ArrayList<>(),
                3.4,
                88185.7);
    }
}
