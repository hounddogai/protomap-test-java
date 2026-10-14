package com.acme.finance.fpna.headcountplan.checkpoint;

/** Where a rolling headcount plan override is in its life cycle. */
public enum RollingHeadcountPlanOverrideStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RollingHeadcountPlanOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
