package com.acme.finance.spendctl.purchasecard.bundle;

/** Where a purchase card slot is in its life cycle. */
public enum PurchaseCardSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PurchaseCardSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
