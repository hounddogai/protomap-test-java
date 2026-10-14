package com.acme.finance.spendctl.receipt.receiptscore;

public final class PrimaryReceiptScores {
    private PrimaryReceiptScores() {}

    /** Starts a primary receipt score in status open. */
    public static PrimaryReceiptScore newPrimaryReceiptScore(String code, String label) {
        return new PrimaryReceiptScore(code, label, 0, "", 0, 0.0, 0, 0.0, PrimaryReceiptScoreStatus.OPEN);
    }
}
