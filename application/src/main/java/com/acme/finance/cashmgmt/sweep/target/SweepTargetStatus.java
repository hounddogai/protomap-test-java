package com.acme.finance.cashmgmt.sweep.target;

/** Where a sweep target is in its life cycle. */
public enum SweepTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SweepTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
