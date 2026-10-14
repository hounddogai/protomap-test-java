package com.acme.finance.spendctl.purchasecard.cardtier;

public final class PurchaseCardDigests {
    private PurchaseCardDigests() {}

    /** Starts a purchase card digest in status created. */
    public static PurchaseCardDigest newPurchaseCardDigest(String code, String name) {
        return new PurchaseCardDigest(
                code,
                name,
                "",
                0,
                0.0,
                0.0,
                "",
                false,
                false,
                0,
                PurchaseCardDigestStatus.CREATED);
    }
}
