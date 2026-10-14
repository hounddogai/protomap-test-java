package com.acme.finance.spendctl.purchasecard.quota;

public final class PurchaseCardSnapshots {
    private PurchaseCardSnapshots() {}

    /** Starts a purchase card snapshot in status draft. */
    public static PurchaseCardSnapshot newPurchaseCardSnapshot(String code, String name) {
        return new PurchaseCardSnapshot(code, name, "", "", 0.0, PurchaseCardSnapshotStatus.DRAFT);
    }
}
