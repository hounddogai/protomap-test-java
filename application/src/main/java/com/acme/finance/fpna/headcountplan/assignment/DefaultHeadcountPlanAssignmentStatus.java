package com.acme.finance.fpna.headcountplan.assignment;

/** Where a default headcount plan assignment is in its life cycle. */
public enum DefaultHeadcountPlanAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultHeadcountPlanAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
