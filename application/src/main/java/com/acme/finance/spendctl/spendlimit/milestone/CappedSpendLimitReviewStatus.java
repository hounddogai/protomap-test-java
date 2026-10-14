package com.acme.finance.spendctl.spendlimit.milestone;

/** Where a capped spend limit review is in its life cycle. */
public enum CappedSpendLimitReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedSpendLimitReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
