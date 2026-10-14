package com.acme.finance.closeops.accrual.claim;

public final class AccrualScores {
    private AccrualScores() {}

    /** Starts a accrual score in status proposed. */
    public static AccrualScore newAccrualScore(String code, String label) {
        return new AccrualScore(code, label, "", "", "", 0.0, AccrualScoreStatus.PROPOSED);
    }
}
