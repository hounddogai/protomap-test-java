package com.acme.finance.taxops.taxreturn.assignment;

/** Where a legacy tax return window is in its life cycle. */
public enum LegacyTaxReturnWindowStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyTaxReturnWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
