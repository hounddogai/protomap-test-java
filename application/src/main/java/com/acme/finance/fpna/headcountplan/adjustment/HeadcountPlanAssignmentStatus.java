package com.acme.finance.fpna.headcountplan.adjustment;

/** Where a headcount plan assignment is in its life cycle. */
public enum HeadcountPlanAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    HeadcountPlanAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
