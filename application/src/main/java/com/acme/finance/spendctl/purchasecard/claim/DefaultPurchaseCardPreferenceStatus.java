package com.acme.finance.spendctl.purchasecard.claim;

/** Where a default purchase card preference is in its life cycle. */
public enum DefaultPurchaseCardPreferenceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultPurchaseCardPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
