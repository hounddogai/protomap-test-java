package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseTierWorkflows {
    private PeriodCloseTierWorkflows() {}

    public static PeriodCloseTierManager newPeriodCloseTierManager(PeriodCloseTierStore store, Clock clock) {
        return new PeriodCloseTierManager(
                store,
                PeriodCloseTierRules.defaultPeriodCloseTierValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseTierEngines.defaultPeriodCloseTierEngine());
    }
}
