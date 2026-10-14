package com.acme.finance.closeops.journal.journalpreference;

/** Where a manual journal adjustment is in its life cycle. */
public enum ManualJournalAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualJournalAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
