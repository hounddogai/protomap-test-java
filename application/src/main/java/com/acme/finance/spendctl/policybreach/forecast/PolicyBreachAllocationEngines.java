package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachAllocationEngines {
    private PolicyBreachAllocationEngines() {}

    public static PolicyBreachAllocationEngine defaultPolicyBreachAllocationEngine() {
        return new PolicyBreachAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentPolicyBreachAllocationAdjuster(-5.0),
                        new RoundingPolicyBreachAllocationAdjuster(5.0),
                        new CapPolicyBreachAllocationAdjuster(19652.0),
                        new MinimumPolicyBreachAllocationAdjuster(37.4))),
                new ArrayList<>(),
                0.1,
                60140.7);
    }
}
