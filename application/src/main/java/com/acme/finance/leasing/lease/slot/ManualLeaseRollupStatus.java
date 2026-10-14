package com.acme.finance.leasing.lease.slot;

/** Where a manual lease rollup is in its life cycle. */
public enum ManualLeaseRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualLeaseRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
