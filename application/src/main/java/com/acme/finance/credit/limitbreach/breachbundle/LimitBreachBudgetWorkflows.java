package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachBudgetWorkflows {
    private LimitBreachBudgetWorkflows() {}

    public static LimitBreachBudgetManager newLimitBreachBudgetManager(LimitBreachBudgetStore store, Clock clock) {
        return new LimitBreachBudgetManager(
                store,
                LimitBreachBudgetRules.defaultLimitBreachBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
