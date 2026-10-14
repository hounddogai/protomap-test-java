package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredPoolBudgetWorkflows {
    private TieredPoolBudgetWorkflows() {}

    public static TieredPoolBudgetManager newTieredPoolBudgetManager(TieredPoolBudgetStore store, Clock clock, Registry flags) {
        return new TieredPoolBudgetManager(
                store,
                TieredPoolBudgetRules.defaultTieredPoolBudgetValidator(),
                clock,
                new ArrayList<>(),
                TieredPoolBudgetEngines.defaultTieredPoolBudgetEngine(flags));
    }
}
