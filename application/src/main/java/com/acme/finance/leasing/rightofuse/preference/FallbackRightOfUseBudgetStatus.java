package com.acme.finance.leasing.rightofuse.preference;

/** Where a fallback right of use budget is in its life cycle. */
public enum FallbackRightOfUseBudgetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackRightOfUseBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
