package com.acme.finance.spendctl.purchasecard.snapshot;

public final class FallbackPurchaseCardSnapshots {
    private FallbackPurchaseCardSnapshots() {}

    /** Starts a fallback purchase card snapshot in status proposed. */
    public static FallbackPurchaseCardSnapshot newFallbackPurchaseCardSnapshot(String code, String label) {
        return new FallbackPurchaseCardSnapshot(
                code,
                label,
                "",
                0,
                0,
                0,
                0,
                0.0,
                FallbackPurchaseCardSnapshotStatus.PROPOSED);
    }
}
