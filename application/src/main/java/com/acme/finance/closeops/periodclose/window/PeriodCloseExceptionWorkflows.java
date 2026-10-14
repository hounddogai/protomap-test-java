package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseExceptionWorkflows {
    private PeriodCloseExceptionWorkflows() {}

    public static PeriodCloseExceptionDesk newPeriodCloseExceptionDesk(PeriodCloseExceptionStore store, Clock clock) {
        return new PeriodCloseExceptionDesk(
                store,
                PeriodCloseExceptionRules.defaultPeriodCloseExceptionValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseExceptionEngines.defaultPeriodCloseExceptionEngine());
    }
}
