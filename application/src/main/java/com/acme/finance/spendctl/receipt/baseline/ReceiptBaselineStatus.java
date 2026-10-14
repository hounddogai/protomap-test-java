package com.acme.finance.spendctl.receipt.baseline;

/** Where a receipt baseline is in its life cycle. */
public enum ReceiptBaselineStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ReceiptBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
