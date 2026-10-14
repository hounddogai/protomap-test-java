package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachBatchEngines {
    private PolicyBreachBatchEngines() {}

    public static PolicyBreachBatchEngine defaultPolicyBreachBatchEngine() {
        return new PolicyBreachBatchEngine(
                new ArrayList<>(List.of(
                        new PolicyBreachBatchExpiresAtOffsetAdjuster(0.15),
                        new PercentPolicyBreachBatchAdjuster(11.9),
                        new CapPolicyBreachBatchAdjuster(3549.0),
                        new NamePolicyBreachBatchAdjuster(new HashMap<>(Map.of("west", 0.91, "east", 1.11))),
                        new TieredPolicyBreachBatchAdjuster(
                                new ArrayList<>(List.of(5971.0, 6057.0, 9910.0)),
                                new ArrayList<>(List.of(0.9, 1.13, 1.05))))),
                new ArrayList<>(),
                2.0,
                58876.3);
    }
}
