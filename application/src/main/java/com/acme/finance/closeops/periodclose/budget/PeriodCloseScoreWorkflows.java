package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseScoreWorkflows {
    private PeriodCloseScoreWorkflows() {}

    public static PeriodCloseScoreDesk newPeriodCloseScoreDesk(PeriodCloseScoreStore store, Clock clock, Registry flags) {
        return new PeriodCloseScoreDesk(
                store,
                PeriodCloseScoreRules.defaultPeriodCloseScoreValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseScoreEngines.defaultPeriodCloseScoreEngine(flags));
    }
}
