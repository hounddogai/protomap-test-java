package com.acme.finance.closeops.journal.journalmapping;

/** Where a adaptive journal mapping is in its life cycle. */
public enum AdaptiveJournalMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveJournalMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
