package com.acme.finance.spendctl.purchasecard.score;

/** Where a legacy purchase card slot is in its life cycle. */
public enum LegacyPurchaseCardSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyPurchaseCardSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
