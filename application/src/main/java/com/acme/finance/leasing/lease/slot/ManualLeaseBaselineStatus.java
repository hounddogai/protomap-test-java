package com.acme.finance.leasing.lease.slot;

/** Where a manual lease baseline is in its life cycle. */
public enum ManualLeaseBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualLeaseBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
