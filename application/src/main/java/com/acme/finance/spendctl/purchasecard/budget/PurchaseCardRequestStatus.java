package com.acme.finance.spendctl.purchasecard.budget;

/** Where a purchase card request is in its life cycle. */
public enum PurchaseCardRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PurchaseCardRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
