package com.acme.finance.spendctl.purchasecard.adjustment;

/** Where a weighted purchase card bundle is in its life cycle. */
public enum WeightedPurchaseCardBundleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedPurchaseCardBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
