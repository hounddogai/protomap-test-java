package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledLimitBreachSegmentWorkflows {
    private ScheduledLimitBreachSegmentWorkflows() {}

    public static ScheduledLimitBreachSegmentService newScheduledLimitBreachSegmentService(ScheduledLimitBreachSegmentStore store, Clock clock, Registry flags) {
        return new ScheduledLimitBreachSegmentService(
                store,
                ScheduledLimitBreachSegmentRules.defaultScheduledLimitBreachSegmentValidator(),
                clock,
                new ArrayList<>(),
                ScheduledLimitBreachSegmentEngines.defaultScheduledLimitBreachSegmentEngine(flags));
    }
}
