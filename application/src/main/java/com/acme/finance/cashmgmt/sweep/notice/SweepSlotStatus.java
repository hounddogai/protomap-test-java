package com.acme.finance.cashmgmt.sweep.notice;

/** Where a sweep slot is in its life cycle. */
public enum SweepSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SweepSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
