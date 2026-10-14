package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachOverrideWorkflows {
    private PolicyBreachOverrideWorkflows() {}

    public static PolicyBreachOverrideCoordinator newPolicyBreachOverrideCoordinator(PolicyBreachOverrideStore store, Clock clock) {
        return new PolicyBreachOverrideCoordinator(
                store,
                PolicyBreachOverrideRules.defaultPolicyBreachOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
