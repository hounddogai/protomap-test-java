package com.acme.finance.closeops.journal.journalpreference;

public final class ManualJournalAdjustments {
    private ManualJournalAdjustments() {}

    /** Starts a manual journal adjustment in status new. */
    public static ManualJournalAdjustment newManualJournalAdjustment(String code, String name) {
        return new ManualJournalAdjustment(code, name, 0.0, 0.0, false, 0, ManualJournalAdjustmentStatus.NEW);
    }
}
