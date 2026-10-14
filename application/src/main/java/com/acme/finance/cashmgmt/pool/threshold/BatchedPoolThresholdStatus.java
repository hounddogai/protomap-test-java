package com.acme.finance.cashmgmt.pool.threshold;

/** Where a batched pool threshold is in its life cycle. */
public enum BatchedPoolThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedPoolThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
