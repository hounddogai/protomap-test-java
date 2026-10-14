package com.acme.finance.spendctl.spendlimit.limitpreference;

/** Where a batched spend limit target is in its life cycle. */
public enum BatchedSpendLimitTargetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedSpendLimitTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
