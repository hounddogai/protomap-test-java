package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachRequestWorkflows {
    private PolicyBreachRequestWorkflows() {}

    public static PolicyBreachRequestDesk newPolicyBreachRequestDesk(PolicyBreachRequestStore store, Clock clock) {
        return new PolicyBreachRequestDesk(
                store,
                PolicyBreachRequestRules.defaultPolicyBreachRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
