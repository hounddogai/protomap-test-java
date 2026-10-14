package com.acme.finance.cashmgmt.pool.mapping;

/** Where a pool policy is in its life cycle. */
public enum PoolPolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PoolPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
