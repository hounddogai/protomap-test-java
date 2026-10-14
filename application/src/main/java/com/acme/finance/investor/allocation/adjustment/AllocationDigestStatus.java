package com.acme.finance.investor.allocation.adjustment;

/** Where a allocation digest is in its life cycle. */
public enum AllocationDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AllocationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
