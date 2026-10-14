package com.acme.finance.taxops.taxreturn.assignment;

/** Where a legacy tax return review is in its life cycle. */
public enum LegacyTaxReturnReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyTaxReturnReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
