package com.acme.finance.spendctl.purchasecard.adjustment;

/** Where a purchase card window is in its life cycle. */
public enum PurchaseCardWindowStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PurchaseCardWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
