package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduleLedgerWorkflows {
    private ScheduleLedgerWorkflows() {}

    public static ScheduleLedgerDesk newScheduleLedgerDesk(ScheduleLedgerStore store, Clock clock, Registry flags) {
        return new ScheduleLedgerDesk(
                store,
                ScheduleLedgerRules.defaultScheduleLedgerValidator(),
                clock,
                new ArrayList<>(),
                ScheduleLedgerEngines.defaultScheduleLedgerEngine(flags));
    }
}
