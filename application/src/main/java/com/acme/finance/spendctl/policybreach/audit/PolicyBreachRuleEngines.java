package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachRuleEngines {
    private PolicyBreachRuleEngines() {}

    public static PolicyBreachRuleEngine defaultPolicyBreachRuleEngine() {
        return new PolicyBreachRuleEngine(
                new ArrayList<>(List.of(
                        new CapPolicyBreachRuleAdjuster(3827.0),
                        new TieredPolicyBreachRuleAdjuster(
                                new ArrayList<>(List.of(1555.0, 2888.0)),
                                new ArrayList<>(List.of(0.97, 0.98))),
                        new SourcePolicyBreachRuleAdjuster(new HashMap<>(Map.of("north", 1.38, "central", 1.35))),
                        new PolicyBreachRuleScoreOffsetAdjuster(1.5))),
                new ArrayList<>(),
                3.9,
                27771.6);
    }
}
