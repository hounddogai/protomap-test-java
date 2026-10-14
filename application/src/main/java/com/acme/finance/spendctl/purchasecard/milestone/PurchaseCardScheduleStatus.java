package com.acme.finance.spendctl.purchasecard.milestone;

/** Where a purchase card schedule is in its life cycle. */
public enum PurchaseCardScheduleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PurchaseCardScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
