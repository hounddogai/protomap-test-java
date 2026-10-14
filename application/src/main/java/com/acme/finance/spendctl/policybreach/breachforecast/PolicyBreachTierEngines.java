package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachTierEngines {
    private PolicyBreachTierEngines() {}

    public static PolicyBreachTierEngine defaultPolicyBreachTierEngine() {
        return new PolicyBreachTierEngine(
                new ArrayList<>(List.of(
                        new RoundingPolicyBreachTierAdjuster(0.5),
                        new TieredPolicyBreachTierAdjuster(
                                new ArrayList<>(List.of(3209.0, 4658.0, 9279.0)),
                                new ArrayList<>(List.of(1.2, 1.0, 0.84))),
                        new CountryPolicyBreachTierAdjuster(new HashMap<>(Map.of("south", 0.76, "online", 0.84))),
                        new PercentPolicyBreachTierAdjuster(1.7),
                        new CapPolicyBreachTierAdjuster(3384.0))),
                new ArrayList<>(),
                1.8,
                61714.9);
    }
}
