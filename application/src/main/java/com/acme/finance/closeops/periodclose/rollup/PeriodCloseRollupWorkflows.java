package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseRollupWorkflows {
    private PeriodCloseRollupWorkflows() {}

    public static PeriodCloseRollupService newPeriodCloseRollupService(PeriodCloseRollupStore store, Clock clock) {
        return new PeriodCloseRollupService(
                store,
                PeriodCloseRollupRules.defaultPeriodCloseRollupValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseRollupEngines.defaultPeriodCloseRollupEngine());
    }
}
