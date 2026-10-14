package com.acme.finance.leasing.amortization.overrideitem;

/** Where a pending amortization digest is in its life cycle. */
public enum PendingAmortizationDigestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PendingAmortizationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
