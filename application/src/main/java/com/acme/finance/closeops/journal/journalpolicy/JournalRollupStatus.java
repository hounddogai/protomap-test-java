package com.acme.finance.closeops.journal.journalpolicy;

/** Where a journal rollup is in its life cycle. */
public enum JournalRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    JournalRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
