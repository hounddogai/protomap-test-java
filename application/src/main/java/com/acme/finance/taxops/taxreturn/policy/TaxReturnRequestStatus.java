package com.acme.finance.taxops.taxreturn.policy;

/** Where a tax return request is in its life cycle. */
public enum TaxReturnRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TaxReturnRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
