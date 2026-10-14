package com.acme.finance.spendctl.spendlimit.notice;

/** Where a default spend limit review is in its life cycle. */
public enum DefaultSpendLimitReviewStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultSpendLimitReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
