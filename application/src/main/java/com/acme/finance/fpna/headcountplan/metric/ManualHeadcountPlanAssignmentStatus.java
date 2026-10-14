package com.acme.finance.fpna.headcountplan.metric;

/** Where a manual headcount plan assignment is in its life cycle. */
public enum ManualHeadcountPlanAssignmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ManualHeadcountPlanAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
