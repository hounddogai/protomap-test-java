package com.acme.finance.leasing.lease.manifest;

/** Where a lease mapping is in its life cycle. */
public enum LeaseMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LeaseMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
