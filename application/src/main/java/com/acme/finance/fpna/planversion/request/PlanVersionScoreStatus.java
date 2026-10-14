package com.acme.finance.fpna.planversion.request;

/** Where a plan version score is in its life cycle. */
public enum PlanVersionScoreStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PlanVersionScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
