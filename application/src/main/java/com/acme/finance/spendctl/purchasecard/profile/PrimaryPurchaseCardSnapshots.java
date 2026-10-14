package com.acme.finance.spendctl.purchasecard.profile;

public final class PrimaryPurchaseCardSnapshots {
    private PrimaryPurchaseCardSnapshots() {}

    /** Starts a primary purchase card snapshot in status proposed. */
    public static PrimaryPurchaseCardSnapshot newPrimaryPurchaseCardSnapshot(String code, String name) {
        return new PrimaryPurchaseCardSnapshot(
                code,
                name,
                "",
                0.0,
                0,
                false,
                PrimaryPurchaseCardSnapshotStatus.PROPOSED);
    }
}
