package com.acme.finance.spendctl.spendlimit.bundle;

/** Where a default spend limit claim is in its life cycle. */
public enum DefaultSpendLimitClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultSpendLimitClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
