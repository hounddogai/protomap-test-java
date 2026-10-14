package com.acme.finance.cashmgmt.pool.rollup;

/** Where a pool threshold is in its life cycle. */
public enum PoolThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PoolThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
