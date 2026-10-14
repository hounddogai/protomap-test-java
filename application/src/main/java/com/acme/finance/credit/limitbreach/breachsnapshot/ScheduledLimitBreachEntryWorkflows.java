package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledLimitBreachEntryWorkflows {
    private ScheduledLimitBreachEntryWorkflows() {}

    public static ScheduledLimitBreachEntryDesk newScheduledLimitBreachEntryDesk(ScheduledLimitBreachEntryStore store, Clock clock, Registry flags) {
        return new ScheduledLimitBreachEntryDesk(
                store,
                ScheduledLimitBreachEntryRules.defaultScheduledLimitBreachEntryValidator(),
                clock,
                new ArrayList<>(),
                ScheduledLimitBreachEntryEngines.defaultScheduledLimitBreachEntryEngine(flags));
    }
}
