package com.acme.finance.closeops.periodclose.closeallocation;

/** Where a strict period close milestone is in its life cycle. */
public enum StrictPeriodCloseMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictPeriodCloseMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
