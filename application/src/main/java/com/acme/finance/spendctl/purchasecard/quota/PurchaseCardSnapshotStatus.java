package com.acme.finance.spendctl.purchasecard.quota;

/** Where a purchase card snapshot is in its life cycle. */
public enum PurchaseCardSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PurchaseCardSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
