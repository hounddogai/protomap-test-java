package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseVarianceWorkflows {
    private PeriodCloseVarianceWorkflows() {}

    public static PeriodCloseVarianceCoordinator newPeriodCloseVarianceCoordinator(PeriodCloseVarianceStore store, Clock clock, Registry flags) {
        return new PeriodCloseVarianceCoordinator(
                store,
                PeriodCloseVarianceRules.defaultPeriodCloseVarianceValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseVarianceEngines.defaultPeriodCloseVarianceEngine(flags));
    }
}
