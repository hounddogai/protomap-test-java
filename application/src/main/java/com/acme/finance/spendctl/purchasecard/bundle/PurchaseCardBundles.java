package com.acme.finance.spendctl.purchasecard.bundle;

public final class PurchaseCardBundles {
    private PurchaseCardBundles() {}

    /** Starts a purchase card bundle in status open. */
    public static PurchaseCardBundle newPurchaseCardBundle(String code, String title) {
        return new PurchaseCardBundle(code, title, "", 0.0, "", 0.0, 0.0, PurchaseCardBundleStatus.OPEN);
    }
}
