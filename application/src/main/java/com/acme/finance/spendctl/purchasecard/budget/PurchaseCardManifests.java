package com.acme.finance.spendctl.purchasecard.budget;

public final class PurchaseCardManifests {
    private PurchaseCardManifests() {}

    /** Starts a purchase card manifest in status requested. */
    public static PurchaseCardManifest newPurchaseCardManifest(String code, String label) {
        return new PurchaseCardManifest(code, label, 0.0, 0.0, 0, 0, "", 0.0, PurchaseCardManifestStatus.REQUESTED);
    }
}
