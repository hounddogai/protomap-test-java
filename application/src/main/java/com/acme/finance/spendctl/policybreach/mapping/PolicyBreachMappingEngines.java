package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachMappingEngines {
    private PolicyBreachMappingEngines() {}

    public static PolicyBreachMappingEngine defaultPolicyBreachMappingEngine() {
        return new PolicyBreachMappingEngine(
                new ArrayList<>(List.of(
                        new TitlePolicyBreachMappingAdjuster(new HashMap<>(Map.of("online", 0.78))),
                        new RoundingPolicyBreachMappingAdjuster(0.05),
                        new PercentPolicyBreachMappingAdjuster(-18.3),
                        new MinimumPolicyBreachMappingAdjuster(29.8),
                        new TieredPolicyBreachMappingAdjuster(
                                new ArrayList<>(List.of(5538.0, 5627.0, 9685.0, 9928.0)),
                                new ArrayList<>(List.of(0.88, 1.17, 1.14, 1.04))),
                        new CapPolicyBreachMappingAdjuster(7076.0))),
                new ArrayList<>(),
                3.3,
                82641.8);
    }
}
