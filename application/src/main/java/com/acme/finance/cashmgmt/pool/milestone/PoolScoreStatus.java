package com.acme.finance.cashmgmt.pool.milestone;

/** Where a pool score is in its life cycle. */
public enum PoolScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PoolScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
