package com.acme.finance.taxops.taxreturn.draft;

/** Where a default tax return request is in its life cycle. */
public enum DefaultTaxReturnRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultTaxReturnRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
