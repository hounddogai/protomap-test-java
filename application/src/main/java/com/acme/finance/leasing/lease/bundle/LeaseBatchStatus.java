package com.acme.finance.leasing.lease.bundle;

/** Where a lease batch is in its life cycle. */
public enum LeaseBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LeaseBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
