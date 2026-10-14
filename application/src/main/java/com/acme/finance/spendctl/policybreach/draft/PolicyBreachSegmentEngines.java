package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachSegmentEngines {
    private PolicyBreachSegmentEngines() {}

    public static PolicyBreachSegmentEngine defaultPolicyBreachSegmentEngine() {
        return new PolicyBreachSegmentEngine(
                new ArrayList<>(List.of(
                        new LabelPolicyBreachSegmentAdjuster(new HashMap<>(Map.of("north", 1.29, "south", 0.92))),
                        new RoundingPolicyBreachSegmentAdjuster(0.25),
                        new PercentPolicyBreachSegmentAdjuster(20.1))),
                new ArrayList<>(),
                4.2,
                46946.6);
    }
}
