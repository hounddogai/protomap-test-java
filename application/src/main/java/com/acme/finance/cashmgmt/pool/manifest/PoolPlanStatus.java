package com.acme.finance.cashmgmt.pool.manifest;

/** Where a pool plan is in its life cycle. */
public enum PoolPlanStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PoolPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
