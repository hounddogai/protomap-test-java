package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AccrualBudgetWorkflows {
    private AccrualBudgetWorkflows() {}

    public static AccrualBudgetManager newAccrualBudgetManager(AccrualBudgetStore store, Clock clock, Registry flags) {
        return new AccrualBudgetManager(
                store,
                AccrualBudgetRules.defaultAccrualBudgetValidator(),
                clock,
                new ArrayList<>(),
                AccrualBudgetEngines.defaultAccrualBudgetEngine(flags));
    }
}
