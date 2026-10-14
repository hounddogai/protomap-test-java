package com.acme.finance.credit.creditline.score;

public final class CreditLineScores {
    private CreditLineScores() {}

    /** Starts a credit line score in status proposed. */
    public static CreditLineScore newCreditLineScore(String code, String label) {
        return new CreditLineScore(code, label, false, 0, false, 0, 0.0, 0, "", "", CreditLineScoreStatus.PROPOSED);
    }
}
