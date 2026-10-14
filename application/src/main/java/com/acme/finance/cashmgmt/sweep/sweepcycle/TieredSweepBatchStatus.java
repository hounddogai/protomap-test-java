package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** Where a tiered sweep batch is in its life cycle. */
public enum TieredSweepBatchStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredSweepBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
