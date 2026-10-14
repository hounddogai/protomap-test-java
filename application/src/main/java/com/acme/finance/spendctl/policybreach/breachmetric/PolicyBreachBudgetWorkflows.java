package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PolicyBreachBudgetWorkflows {
    private PolicyBreachBudgetWorkflows() {}

    public static PolicyBreachBudgetDesk newPolicyBreachBudgetDesk(PolicyBreachBudgetStore store, Clock clock) {
        return new PolicyBreachBudgetDesk(
                store,
                PolicyBreachBudgetRules.defaultPolicyBreachBudgetValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachBudgetEngines.defaultPolicyBreachBudgetEngine());
    }
}
