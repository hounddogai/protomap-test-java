package com.acme.finance.cashmgmt.pool.allocation;

/** Where a pool group is in its life cycle. */
public enum PoolGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PoolGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
