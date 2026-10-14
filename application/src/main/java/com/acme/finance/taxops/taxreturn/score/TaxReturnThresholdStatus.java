package com.acme.finance.taxops.taxreturn.score;

/** Where a tax return threshold is in its life cycle. */
public enum TaxReturnThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TaxReturnThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
