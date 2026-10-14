package com.acme.finance.spendctl.purchasecard.assignment;

/** Where a purchase card variance is in its life cycle. */
public enum PurchaseCardVarianceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PurchaseCardVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
