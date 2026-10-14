package com.acme.finance.spendctl.purchasecard.tier;

/** Where a purchase card tier is in its life cycle. */
public enum PurchaseCardTierStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PurchaseCardTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
