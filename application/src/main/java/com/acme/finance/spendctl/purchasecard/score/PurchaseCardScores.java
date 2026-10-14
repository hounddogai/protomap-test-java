package com.acme.finance.spendctl.purchasecard.score;

public final class PurchaseCardScores {
    private PurchaseCardScores() {}

    /** Starts a purchase card score in status idle. */
    public static PurchaseCardScore newPurchaseCardScore(String code, String title) {
        return new PurchaseCardScore(code, title, "", "", 0, "", "", "", false, 0.0, 0.0, PurchaseCardScoreStatus.IDLE);
    }
}
