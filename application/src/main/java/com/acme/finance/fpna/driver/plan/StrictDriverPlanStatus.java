package com.acme.finance.fpna.driver.plan;

/** Where a strict driver plan is in its life cycle. */
public enum StrictDriverPlanStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictDriverPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
