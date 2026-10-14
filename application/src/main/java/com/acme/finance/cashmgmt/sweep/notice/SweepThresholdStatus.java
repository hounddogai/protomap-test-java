package com.acme.finance.cashmgmt.sweep.notice;

/** Where a sweep threshold is in its life cycle. */
public enum SweepThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SweepThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
