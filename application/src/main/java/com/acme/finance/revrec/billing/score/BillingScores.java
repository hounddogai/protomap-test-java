package com.acme.finance.revrec.billing.score;

public final class BillingScores {
    private BillingScores() {}

    /** Starts a billing score in status requested. */
    public static BillingScore newBillingScore(String code, String label) {
        return new BillingScore(code, label, 0, 0.0, "", "", BillingScoreStatus.REQUESTED);
    }
}
