package com.acme.finance.spendctl.receipt.score;

public final class CappedReceiptScores {
    private CappedReceiptScores() {}

    /** Starts a capped receipt score in status new. */
    public static CappedReceiptScore newCappedReceiptScore(String code, String name) {
        return new CappedReceiptScore(code, name, 0.0, "", false, 0.0, "", CappedReceiptScoreStatus.NEW);
    }
}
