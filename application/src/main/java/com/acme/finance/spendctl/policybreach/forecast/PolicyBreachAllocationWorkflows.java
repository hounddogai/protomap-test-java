package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachAllocationWorkflows {
    private PolicyBreachAllocationWorkflows() {}

    public static PolicyBreachAllocationCoordinator newPolicyBreachAllocationCoordinator(PolicyBreachAllocationStore store, Clock clock) {
        return new PolicyBreachAllocationCoordinator(
                store,
                PolicyBreachAllocationRules.defaultPolicyBreachAllocationValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachAllocationEngines.defaultPolicyBreachAllocationEngine());
    }
}
