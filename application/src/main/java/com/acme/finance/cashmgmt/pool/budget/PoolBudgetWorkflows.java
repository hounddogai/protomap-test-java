package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PoolBudgetWorkflows {
    private PoolBudgetWorkflows() {}

    public static PoolBudgetCoordinator newPoolBudgetCoordinator(PoolBudgetStore store, Clock clock, Registry flags) {
        return new PoolBudgetCoordinator(
                store,
                PoolBudgetRules.defaultPoolBudgetValidator(),
                clock,
                new ArrayList<>(),
                PoolBudgetEngines.defaultPoolBudgetEngine(flags));
    }
}
