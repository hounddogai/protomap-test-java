package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachProfileWorkflows {
    private PolicyBreachProfileWorkflows() {}

    public static PolicyBreachProfileService newPolicyBreachProfileService(PolicyBreachProfileStore store, Clock clock) {
        return new PolicyBreachProfileService(
                store,
                PolicyBreachProfileRules.defaultPolicyBreachProfileValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachProfileEngines.defaultPolicyBreachProfileEngine());
    }
}
