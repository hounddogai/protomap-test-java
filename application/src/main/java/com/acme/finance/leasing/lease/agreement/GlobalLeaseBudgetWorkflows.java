package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalLeaseBudgetWorkflows {
    private GlobalLeaseBudgetWorkflows() {}

    public static GlobalLeaseBudgetService newGlobalLeaseBudgetService(GlobalLeaseBudgetStore store, Clock clock) {
        return new GlobalLeaseBudgetService(
                store,
                GlobalLeaseBudgetRules.defaultGlobalLeaseBudgetValidator(),
                clock,
                new ArrayList<>(),
                GlobalLeaseBudgetEngines.defaultGlobalLeaseBudgetEngine());
    }
}
