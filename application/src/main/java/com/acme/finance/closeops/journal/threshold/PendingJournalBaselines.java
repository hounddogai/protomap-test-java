package com.acme.finance.closeops.journal.threshold;

public final class PendingJournalBaselines {
    private PendingJournalBaselines() {}

    /** Starts a pending journal baseline in status requested. */
    public static PendingJournalBaseline newPendingJournalBaseline(String code, String name) {
        return new PendingJournalBaseline(code, name, "", "", 0.0, 0.0, 0, "", PendingJournalBaselineStatus.REQUESTED);
    }
}
