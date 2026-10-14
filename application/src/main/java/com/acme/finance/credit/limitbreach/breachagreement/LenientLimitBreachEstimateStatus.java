package com.acme.finance.credit.limitbreach.breachagreement;

/** Where a lenient limit breach estimate is in its life cycle. */
public enum LenientLimitBreachEstimateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientLimitBreachEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
