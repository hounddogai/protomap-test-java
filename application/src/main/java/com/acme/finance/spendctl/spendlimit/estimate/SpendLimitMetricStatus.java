package com.acme.finance.spendctl.spendlimit.estimate;

/** Where a spend limit metric is in its life cycle. */
public enum SpendLimitMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SpendLimitMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
