package com.acme.finance.fpna.headcountplan.metric;

/** Where a adaptive headcount plan adjustment is in its life cycle. */
public enum AdaptiveHeadcountPlanAdjustmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveHeadcountPlanAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
