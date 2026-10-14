package com.acme.finance.closeops.accrual.score;

public final class WeightedAccrualScores {
    private WeightedAccrualScores() {}

    /** Starts a weighted accrual score in status idle. */
    public static WeightedAccrualScore newWeightedAccrualScore(String code, String title) {
        return new WeightedAccrualScore(code, title, false, 0, false, "", "", "", WeightedAccrualScoreStatus.IDLE);
    }
}
