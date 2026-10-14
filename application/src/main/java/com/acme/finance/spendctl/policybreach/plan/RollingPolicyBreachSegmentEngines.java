package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingPolicyBreachSegmentEngines {
    private RollingPolicyBreachSegmentEngines() {}

    public static RollingPolicyBreachSegmentEngine defaultRollingPolicyBreachSegmentEngine(Registry flags) {
        return new RollingPolicyBreachSegmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingPolicyBreachSegmentAdjuster(flags, "rolling-policy-breach-segment-fallback", -8.1),
                        new PercentRollingPolicyBreachSegmentAdjuster(22.8),
                        new RoundingRollingPolicyBreachSegmentAdjuster(1.0),
                        new CapRollingPolicyBreachSegmentAdjuster(1479.0),
                        new RollingPolicyBreachSegmentExpiresAtOffsetAdjuster(1.01))),
                new ArrayList<>(),
                1.5,
                80893.0);
    }
}
