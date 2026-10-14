package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachGroupWorkflows {
    private PolicyBreachGroupWorkflows() {}

    public static PolicyBreachGroupManager newPolicyBreachGroupManager(PolicyBreachGroupStore store, Clock clock) {
        return new PolicyBreachGroupManager(
                store,
                PolicyBreachGroupRules.defaultPolicyBreachGroupValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachGroupEngines.defaultPolicyBreachGroupEngine());
    }
}
