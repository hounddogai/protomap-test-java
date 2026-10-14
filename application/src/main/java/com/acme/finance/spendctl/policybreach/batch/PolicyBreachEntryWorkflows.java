package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachEntryWorkflows {
    private PolicyBreachEntryWorkflows() {}

    public static PolicyBreachEntryCoordinator newPolicyBreachEntryCoordinator(PolicyBreachEntryStore store, Clock clock) {
        return new PolicyBreachEntryCoordinator(
                store,
                PolicyBreachEntryRules.defaultPolicyBreachEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
