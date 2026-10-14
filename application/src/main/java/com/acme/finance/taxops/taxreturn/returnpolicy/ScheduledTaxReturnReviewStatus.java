package com.acme.finance.taxops.taxreturn.returnpolicy;

/** Where a scheduled tax return review is in its life cycle. */
public enum ScheduledTaxReturnReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledTaxReturnReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
