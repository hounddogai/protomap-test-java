package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachQuotaWorkflows {
    private PolicyBreachQuotaWorkflows() {}

    public static PolicyBreachQuotaCoordinator newPolicyBreachQuotaCoordinator(PolicyBreachQuotaStore store, Clock clock) {
        return new PolicyBreachQuotaCoordinator(
                store,
                PolicyBreachQuotaRules.defaultPolicyBreachQuotaValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachQuotaEngines.defaultPolicyBreachQuotaEngine());
    }
}
