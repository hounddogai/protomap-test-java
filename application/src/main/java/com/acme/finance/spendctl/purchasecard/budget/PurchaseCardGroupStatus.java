package com.acme.finance.spendctl.purchasecard.budget;

/** Where a purchase card group is in its life cycle. */
public enum PurchaseCardGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PurchaseCardGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
