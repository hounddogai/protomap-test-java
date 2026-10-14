package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachWindowWorkflows {
    private PolicyBreachWindowWorkflows() {}

    public static PolicyBreachWindowService newPolicyBreachWindowService(PolicyBreachWindowStore store, Clock clock) {
        return new PolicyBreachWindowService(
                store,
                PolicyBreachWindowRules.defaultPolicyBreachWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
