package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** Where a adaptive sweep group is in its life cycle. */
public enum AdaptiveSweepGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveSweepGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
