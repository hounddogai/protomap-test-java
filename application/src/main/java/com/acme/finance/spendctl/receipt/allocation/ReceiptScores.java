package com.acme.finance.spendctl.receipt.allocation;

public final class ReceiptScores {
    private ReceiptScores() {}

    /** Starts a receipt score in status created. */
    public static ReceiptScore newReceiptScore(String code, String name) {
        return new ReceiptScore(code, name, "", "", false, 0, "", 0, "", "", ReceiptScoreStatus.CREATED);
    }
}
