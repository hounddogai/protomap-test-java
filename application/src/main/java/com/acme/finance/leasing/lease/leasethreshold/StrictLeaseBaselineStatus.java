package com.acme.finance.leasing.lease.leasethreshold;

/** Where a strict lease baseline is in its life cycle. */
public enum StrictLeaseBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictLeaseBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
