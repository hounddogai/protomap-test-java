package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduleSummaryWorkflows {
    private ScheduleSummaryWorkflows() {}

    public static ScheduleSummaryCoordinator newScheduleSummaryCoordinator(ScheduleSummaryStore store, Clock clock) {
        return new ScheduleSummaryCoordinator(
                store,
                ScheduleSummaryRules.defaultScheduleSummaryValidator(),
                clock,
                new ArrayList<>(),
                ScheduleSummaryEngines.defaultScheduleSummaryEngine());
    }
}
