package com.acme.finance.spendctl.policybreach.rollup;

/** Where a policy breach exception is in its life cycle. */
public enum PolicyBreachExceptionStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PolicyBreachExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
