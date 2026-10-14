package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** Where a regional purchase card adjustment is in its life cycle. */
public enum RegionalPurchaseCardAdjustmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalPurchaseCardAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
