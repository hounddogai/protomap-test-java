package com.acme.finance.spendctl.receipt.cycle;

/** Where a weighted receipt claim is in its life cycle. */
public enum WeightedReceiptClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedReceiptClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
