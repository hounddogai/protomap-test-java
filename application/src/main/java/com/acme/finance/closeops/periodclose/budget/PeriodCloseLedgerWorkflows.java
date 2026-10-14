package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseLedgerWorkflows {
    private PeriodCloseLedgerWorkflows() {}

    public static PeriodCloseLedgerManager newPeriodCloseLedgerManager(PeriodCloseLedgerStore store, Clock clock) {
        return new PeriodCloseLedgerManager(
                store,
                PeriodCloseLedgerRules.defaultPeriodCloseLedgerValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseLedgerEngines.defaultPeriodCloseLedgerEngine());
    }
}
