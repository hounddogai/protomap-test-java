package com.acme.finance.cashmgmt.pool.target;

/** Where a pool baseline is in its life cycle. */
public enum PoolBaselineStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PoolBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
