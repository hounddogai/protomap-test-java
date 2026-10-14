package com.acme.finance.taxops.taxreturn.recorditem;

/** Where a tax return draft is in its life cycle. */
public enum TaxReturnDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TaxReturnDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
