package com.acme.finance.spendctl.purchasecard.tier;

public final class PurchaseCardTiers {
    private PurchaseCardTiers() {}

    /** Starts a purchase card tier in status created. */
    public static PurchaseCardTier newPurchaseCardTier(String code, String title) {
        return new PurchaseCardTier(code, title, 0.0, 0, 0, 0.0, "", 0.0, 0.0, 0.0, "", PurchaseCardTierStatus.CREATED);
    }
}
