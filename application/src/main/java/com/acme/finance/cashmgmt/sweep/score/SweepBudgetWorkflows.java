package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SweepBudgetWorkflows {
    private SweepBudgetWorkflows() {}

    public static SweepBudgetCoordinator newSweepBudgetCoordinator(SweepBudgetStore store, Clock clock, Registry flags) {
        return new SweepBudgetCoordinator(
                store,
                SweepBudgetRules.defaultSweepBudgetValidator(),
                clock,
                new ArrayList<>(),
                SweepBudgetEngines.defaultSweepBudgetEngine(flags));
    }
}
