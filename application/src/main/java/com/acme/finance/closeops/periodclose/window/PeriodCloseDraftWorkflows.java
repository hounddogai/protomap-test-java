package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseDraftWorkflows {
    private PeriodCloseDraftWorkflows() {}

    public static PeriodCloseDraftService newPeriodCloseDraftService(PeriodCloseDraftStore store, Clock clock) {
        return new PeriodCloseDraftService(
                store,
                PeriodCloseDraftRules.defaultPeriodCloseDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
