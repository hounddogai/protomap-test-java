package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachGroupEngines {
    private PolicyBreachGroupEngines() {}

    public static PolicyBreachGroupEngine defaultPolicyBreachGroupEngine() {
        return new PolicyBreachGroupEngine(
                new ArrayList<>(List.of(
                        new TieredPolicyBreachGroupAdjuster(
                                new ArrayList<>(List.of(7015.0, 7152.0)),
                                new ArrayList<>(List.of(0.92, 0.82))),
                        new CapPolicyBreachGroupAdjuster(11568.0),
                        new SourcePolicyBreachGroupAdjuster(new HashMap<>(Map.of("retail", 1.15, "north", 0.77))),
                        new MinimumPolicyBreachGroupAdjuster(47.5))),
                new ArrayList<>(),
                0.7,
                79406.0);
    }
}
