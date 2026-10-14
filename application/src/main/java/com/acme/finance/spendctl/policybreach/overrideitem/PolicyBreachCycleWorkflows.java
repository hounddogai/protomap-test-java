package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachCycleWorkflows {
    private PolicyBreachCycleWorkflows() {}

    public static PolicyBreachCycleDesk newPolicyBreachCycleDesk(PolicyBreachCycleStore store, Clock clock) {
        return new PolicyBreachCycleDesk(
                store,
                PolicyBreachCycleRules.defaultPolicyBreachCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
