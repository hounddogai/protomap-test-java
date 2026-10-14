package com.acme.finance.closeops.journal.mapping;

/** Where a capped journal allocation is in its life cycle. */
public enum CappedJournalAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedJournalAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
