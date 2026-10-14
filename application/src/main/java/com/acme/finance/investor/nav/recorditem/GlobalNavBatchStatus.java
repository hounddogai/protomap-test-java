package com.acme.finance.investor.nav.recorditem;

/** Where a global nav batch is in its life cycle. */
public enum GlobalNavBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalNavBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
