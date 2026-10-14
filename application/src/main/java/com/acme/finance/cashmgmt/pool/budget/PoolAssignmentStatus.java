package com.acme.finance.cashmgmt.pool.budget;

/** Where a pool assignment is in its life cycle. */
public enum PoolAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PoolAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
