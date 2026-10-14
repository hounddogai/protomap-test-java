package com.acme.finance.spendctl.purchasecard.cardtier;

/** Where a purchase card digest is in its life cycle. */
public enum PurchaseCardDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PurchaseCardDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
