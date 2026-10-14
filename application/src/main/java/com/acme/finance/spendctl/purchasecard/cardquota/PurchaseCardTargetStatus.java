package com.acme.finance.spendctl.purchasecard.cardquota;

/** Where a purchase card target is in its life cycle. */
public enum PurchaseCardTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PurchaseCardTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
