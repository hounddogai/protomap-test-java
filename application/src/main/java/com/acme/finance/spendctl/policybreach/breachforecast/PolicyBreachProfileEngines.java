package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachProfileEngines {
    private PolicyBreachProfileEngines() {}

    public static PolicyBreachProfileEngine defaultPolicyBreachProfileEngine() {
        return new PolicyBreachProfileEngine(
                new ArrayList<>(List.of(
                        new MinimumPolicyBreachProfileAdjuster(36.4),
                        new RoundingPolicyBreachProfileAdjuster(0.25),
                        new CapPolicyBreachProfileAdjuster(2990.0))),
                new ArrayList<>(),
                4.9,
                45463.5);
    }
}
