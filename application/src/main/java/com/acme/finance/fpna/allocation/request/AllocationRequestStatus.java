package com.acme.finance.fpna.allocation.request;

/** Where a allocation request is in its life cycle. */
public enum AllocationRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AllocationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
