package com.acme.finance.spendctl.purchasecard.cardtier;

public final class FallbackPurchaseCardTiers {
    private FallbackPurchaseCardTiers() {}

    /** Starts a fallback purchase card tier in status requested. */
    public static FallbackPurchaseCardTier newFallbackPurchaseCardTier(String code, String label) {
        return new FallbackPurchaseCardTier(
                code,
                label,
                0,
                "",
                0.0,
                "",
                0.0,
                "",
                "",
                "",
                "",
                FallbackPurchaseCardTierStatus.REQUESTED);
    }
}
