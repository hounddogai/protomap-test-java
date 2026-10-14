package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledRatingSummaryWorkflows {
    private ScheduledRatingSummaryWorkflows() {}

    public static ScheduledRatingSummaryWorkflow newScheduledRatingSummaryWorkflow(ScheduledRatingSummaryStore store, Clock clock) {
        return new ScheduledRatingSummaryWorkflow(
                store,
                ScheduledRatingSummaryRules.defaultScheduledRatingSummaryValidator(),
                clock,
                new ArrayList<>(),
                ScheduledRatingSummaryEngines.defaultScheduledRatingSummaryEngine());
    }
}
