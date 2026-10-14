package com.acme.finance.spendctl.spendlimit.request;

/** Where a default spend limit request is in its life cycle. */
public enum DefaultSpendLimitRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultSpendLimitRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
