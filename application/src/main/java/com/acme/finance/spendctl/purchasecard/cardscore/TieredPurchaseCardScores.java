package com.acme.finance.spendctl.purchasecard.cardscore;

public final class TieredPurchaseCardScores {
    private TieredPurchaseCardScores() {}

    /** Starts a tiered purchase card score in status created. */
    public static TieredPurchaseCardScore newTieredPurchaseCardScore(String code, String label) {
        return new TieredPurchaseCardScore(
                code,
                label,
                "",
                0,
                0,
                "",
                0.0,
                "",
                0.0,
                0,
                "",
                TieredPurchaseCardScoreStatus.CREATED);
    }
}
