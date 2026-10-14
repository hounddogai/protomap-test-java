package com.acme.finance.spendctl.spendlimit.limitrule;

/** Where a rolling spend limit review is in its life cycle. */
public enum RollingSpendLimitReviewStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RollingSpendLimitReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
