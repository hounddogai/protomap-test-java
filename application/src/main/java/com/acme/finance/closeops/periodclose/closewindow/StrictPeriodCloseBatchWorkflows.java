package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictPeriodCloseBatchWorkflows {
    private StrictPeriodCloseBatchWorkflows() {}

    public static StrictPeriodCloseBatchCoordinator newStrictPeriodCloseBatchCoordinator(StrictPeriodCloseBatchStore store, Clock clock, Registry flags) {
        return new StrictPeriodCloseBatchCoordinator(
                store,
                StrictPeriodCloseBatchRules.defaultStrictPeriodCloseBatchValidator(),
                clock,
                new ArrayList<>(),
                StrictPeriodCloseBatchEngines.defaultStrictPeriodCloseBatchEngine(flags));
    }
}
