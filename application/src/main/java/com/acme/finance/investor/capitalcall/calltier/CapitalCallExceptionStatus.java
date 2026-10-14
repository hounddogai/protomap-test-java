package com.acme.finance.investor.capitalcall.calltier;

/** Where a capital call exception is in its life cycle. */
public enum CapitalCallExceptionStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CapitalCallExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
