package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledNexusLedgerWorkflows {
    private ScheduledNexusLedgerWorkflows() {}

    public static ScheduledNexusLedgerDesk newScheduledNexusLedgerDesk(ScheduledNexusLedgerStore store, Clock clock) {
        return new ScheduledNexusLedgerDesk(
                store,
                ScheduledNexusLedgerRules.defaultScheduledNexusLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
