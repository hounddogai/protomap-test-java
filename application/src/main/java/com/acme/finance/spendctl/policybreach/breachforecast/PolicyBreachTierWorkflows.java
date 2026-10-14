package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachTierWorkflows {
    private PolicyBreachTierWorkflows() {}

    public static PolicyBreachTierCoordinator newPolicyBreachTierCoordinator(PolicyBreachTierStore store, Clock clock) {
        return new PolicyBreachTierCoordinator(
                store,
                PolicyBreachTierRules.defaultPolicyBreachTierValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachTierEngines.defaultPolicyBreachTierEngine());
    }
}
