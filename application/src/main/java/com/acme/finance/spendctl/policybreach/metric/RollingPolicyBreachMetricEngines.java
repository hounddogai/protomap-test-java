package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingPolicyBreachMetricEngines {
    private RollingPolicyBreachMetricEngines() {}

    public static RollingPolicyBreachMetricEngine defaultRollingPolicyBreachMetricEngine(Registry flags) {
        return new RollingPolicyBreachMetricEngine(
                new ArrayList<>(List.of(
                        new TieredRollingPolicyBreachMetricAdjuster(
                                new ArrayList<>(List.of(152.0, 166.0, 6314.0)),
                                new ArrayList<>(List.of(0.92, 1.18, 1.06))),
                        new RoundingRollingPolicyBreachMetricAdjuster(5.0),
                        new CapRollingPolicyBreachMetricAdjuster(39709.0),
                        new FlaggedRollingPolicyBreachMetricAdjuster(flags, "rolling-policy-breach-metric-scheduled", -8.1))),
                new ArrayList<>(),
                4.8,
                33011.3);
    }
}
