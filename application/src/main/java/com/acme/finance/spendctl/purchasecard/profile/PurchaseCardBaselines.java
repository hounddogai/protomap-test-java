package com.acme.finance.spendctl.purchasecard.profile;

public final class PurchaseCardBaselines {
    private PurchaseCardBaselines() {}

    /** Starts a purchase card baseline in status new. */
    public static PurchaseCardBaseline newPurchaseCardBaseline(String code, String name) {
        return new PurchaseCardBaseline(code, name, 0.0, "", 0.0, 0.0, 0.0, 0, "", PurchaseCardBaselineStatus.NEW);
    }
}
