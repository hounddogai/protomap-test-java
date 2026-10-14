package com.acme.finance.spendctl.purchasecard.profile;

/** Where a primary purchase card snapshot is in its life cycle. */
public enum PrimaryPurchaseCardSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryPurchaseCardSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
