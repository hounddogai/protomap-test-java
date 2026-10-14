package com.acme.finance.closeops.journal.threshold;

/** Where a lenient journal threshold is in its life cycle. */
public enum LenientJournalThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientJournalThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
