package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachItemWorkflows {
    private PolicyBreachItemWorkflows() {}

    public static PolicyBreachItemCoordinator newPolicyBreachItemCoordinator(PolicyBreachItemStore store, Clock clock) {
        return new PolicyBreachItemCoordinator(
                store,
                PolicyBreachItemRules.defaultPolicyBreachItemValidator(),
                clock,
                new ArrayList<>());
    }
}
