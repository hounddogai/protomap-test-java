package com.acme.finance.taxops.taxreturn.template;

/** Where a tax return override is in its life cycle. */
public enum TaxReturnOverrideStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TaxReturnOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
