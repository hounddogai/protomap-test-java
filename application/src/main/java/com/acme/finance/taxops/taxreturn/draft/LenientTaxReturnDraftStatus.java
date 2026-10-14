package com.acme.finance.taxops.taxreturn.draft;

/** Where a lenient tax return draft is in its life cycle. */
public enum LenientTaxReturnDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LenientTaxReturnDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
