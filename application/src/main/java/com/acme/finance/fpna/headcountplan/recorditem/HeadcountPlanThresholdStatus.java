package com.acme.finance.fpna.headcountplan.recorditem;

/** Where a headcount plan threshold is in its life cycle. */
public enum HeadcountPlanThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    HeadcountPlanThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
