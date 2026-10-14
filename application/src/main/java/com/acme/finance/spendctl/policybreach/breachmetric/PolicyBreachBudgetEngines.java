package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachBudgetEngines {
    private PolicyBreachBudgetEngines() {}

    public static PolicyBreachBudgetEngine defaultPolicyBreachBudgetEngine() {
        return new PolicyBreachBudgetEngine(
                new ArrayList<>(List.of(
                        new PolicyBreachBudgetMinimumOffsetAdjuster(1.2),
                        new NamePolicyBreachBudgetAdjuster(
                                new HashMap<>(Map.of("online", 1.07, "retail", 0.92, "central", 0.9))),
                        new MinimumPolicyBreachBudgetAdjuster(25.5),
                        new RoundingPolicyBreachBudgetAdjuster(0.1),
                        new PercentPolicyBreachBudgetAdjuster(-22.5),
                        new TieredPolicyBreachBudgetAdjuster(
                                new ArrayList<>(List.of(7062.0, 7552.0)),
                                new ArrayList<>(List.of(0.95, 1.07))))),
                new ArrayList<>(),
                2.3,
                97491.2);
    }
}
