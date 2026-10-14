package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseSummaryWorkflows {
    private PeriodCloseSummaryWorkflows() {}

    public static PeriodCloseSummaryDesk newPeriodCloseSummaryDesk(PeriodCloseSummaryStore store, Clock clock, Registry flags) {
        return new PeriodCloseSummaryDesk(
                store,
                PeriodCloseSummaryRules.defaultPeriodCloseSummaryValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseSummaryEngines.defaultPeriodCloseSummaryEngine(flags));
    }
}
