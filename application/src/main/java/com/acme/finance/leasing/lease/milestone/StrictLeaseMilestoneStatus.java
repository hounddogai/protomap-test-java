package com.acme.finance.leasing.lease.milestone;

/** Where a strict lease milestone is in its life cycle. */
public enum StrictLeaseMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictLeaseMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
