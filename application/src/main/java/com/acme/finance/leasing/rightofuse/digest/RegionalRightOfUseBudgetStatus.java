package com.acme.finance.leasing.rightofuse.digest;

/** Where a regional right of use budget is in its life cycle. */
public enum RegionalRightOfUseBudgetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalRightOfUseBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
