package com.acme.finance.leasing.amortization.amortizationdraft;

/** Where a regional amortization draft is in its life cycle. */
public enum RegionalAmortizationDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalAmortizationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
