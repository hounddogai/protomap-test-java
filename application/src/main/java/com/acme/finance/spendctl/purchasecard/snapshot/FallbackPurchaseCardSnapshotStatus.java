package com.acme.finance.spendctl.purchasecard.snapshot;

/** Where a fallback purchase card snapshot is in its life cycle. */
public enum FallbackPurchaseCardSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackPurchaseCardSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
