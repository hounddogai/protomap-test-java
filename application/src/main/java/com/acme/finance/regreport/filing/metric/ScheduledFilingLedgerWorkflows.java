package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledFilingLedgerWorkflows {
    private ScheduledFilingLedgerWorkflows() {}

    public static ScheduledFilingLedgerDesk newScheduledFilingLedgerDesk(ScheduledFilingLedgerStore store, Clock clock, Registry flags) {
        return new ScheduledFilingLedgerDesk(
                store,
                ScheduledFilingLedgerRules.defaultScheduledFilingLedgerValidator(),
                clock,
                new ArrayList<>(),
                ScheduledFilingLedgerEngines.defaultScheduledFilingLedgerEngine(flags));
    }
}
