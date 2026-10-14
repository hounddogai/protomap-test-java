package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingJournalAuditWorkflows {
    private PendingJournalAuditWorkflows() {}

    public static PendingJournalAuditCoordinator newPendingJournalAuditCoordinator(PendingJournalAuditStore store, Clock clock, Registry flags) {
        return new PendingJournalAuditCoordinator(
                store,
                PendingJournalAuditRules.defaultPendingJournalAuditValidator(),
                clock,
                new ArrayList<>(),
                PendingJournalAuditEngines.defaultPendingJournalAuditEngine(flags));
    }
}
