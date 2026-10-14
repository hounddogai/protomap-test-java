package com.acme.finance.leasing.lease.checkpoint;

/** Where a pending lease policy is in its life cycle. */
public enum PendingLeasePolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingLeasePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
