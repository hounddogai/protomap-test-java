package com.acme.finance.leasing.lease.leaserollup;

/** Where a tiered lease rollup is in its life cycle. */
public enum TieredLeaseRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredLeaseRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
