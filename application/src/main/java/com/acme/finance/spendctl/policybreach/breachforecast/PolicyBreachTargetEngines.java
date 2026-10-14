package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachTargetEngines {
    private PolicyBreachTargetEngines() {}

    public static PolicyBreachTargetEngine defaultPolicyBreachTargetEngine(Registry flags) {
        return new PolicyBreachTargetEngine(
                new ArrayList<>(List.of(
                        new RoundingPolicyBreachTargetAdjuster(0.05),
                        new FlaggedPolicyBreachTargetAdjuster(flags, "policy-breach-target-capped", 4.0),
                        new TieredPolicyBreachTargetAdjuster(
                                new ArrayList<>(List.of(95.0, 814.0, 5874.0, 9467.0)),
                                new ArrayList<>(List.of(1.05, 0.81, 1.09, 0.93))))),
                new ArrayList<>(),
                0.5,
                23058.0);
    }
}
