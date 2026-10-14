package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;

public final class PendingJournalAudits {
    private PendingJournalAudits() {}

    /** Starts a pending journal audit in status requested. */
    public static PendingJournalAudit newPendingJournalAudit(String code, String name) {
        return new PendingJournalAudit(
                code,
                name,
                0.0,
                false,
                0,
                new ArrayList<>(),
                "",
                "",
                PendingJournalAuditStatus.REQUESTED);
    }
}
