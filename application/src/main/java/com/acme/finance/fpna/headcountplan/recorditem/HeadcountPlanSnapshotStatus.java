package com.acme.finance.fpna.headcountplan.recorditem;

/** Where a headcount plan snapshot is in its life cycle. */
public enum HeadcountPlanSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    HeadcountPlanSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
