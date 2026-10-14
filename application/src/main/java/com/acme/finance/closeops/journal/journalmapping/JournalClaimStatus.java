package com.acme.finance.closeops.journal.journalmapping;

/** Where a journal claim is in its life cycle. */
public enum JournalClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    JournalClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
