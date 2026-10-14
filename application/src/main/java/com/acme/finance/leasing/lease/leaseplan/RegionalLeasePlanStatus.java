package com.acme.finance.leasing.lease.leaseplan;

/** Where a regional lease plan is in its life cycle. */
public enum RegionalLeasePlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalLeasePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
