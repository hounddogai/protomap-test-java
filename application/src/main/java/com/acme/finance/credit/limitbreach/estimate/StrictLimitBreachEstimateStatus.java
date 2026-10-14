package com.acme.finance.credit.limitbreach.estimate;

/** Where a strict limit breach estimate is in its life cycle. */
public enum StrictLimitBreachEstimateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictLimitBreachEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
