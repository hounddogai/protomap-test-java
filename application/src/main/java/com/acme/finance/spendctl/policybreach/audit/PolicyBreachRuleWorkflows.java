package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachRuleWorkflows {
    private PolicyBreachRuleWorkflows() {}

    public static PolicyBreachRuleWorkflow newPolicyBreachRuleWorkflow(PolicyBreachRuleStore store, Clock clock) {
        return new PolicyBreachRuleWorkflow(
                store,
                PolicyBreachRuleRules.defaultPolicyBreachRuleValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachRuleEngines.defaultPolicyBreachRuleEngine());
    }
}
