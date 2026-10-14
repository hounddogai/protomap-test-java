package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachMappingWorkflows {
    private PolicyBreachMappingWorkflows() {}

    public static PolicyBreachMappingWorkflow newPolicyBreachMappingWorkflow(PolicyBreachMappingStore store, Clock clock) {
        return new PolicyBreachMappingWorkflow(
                store,
                PolicyBreachMappingRules.defaultPolicyBreachMappingValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachMappingEngines.defaultPolicyBreachMappingEngine());
    }
}
