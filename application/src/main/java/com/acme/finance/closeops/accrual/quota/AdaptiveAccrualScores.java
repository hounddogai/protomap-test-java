package com.acme.finance.closeops.accrual.quota;

public final class AdaptiveAccrualScores {
    private AdaptiveAccrualScores() {}

    /** Starts a adaptive accrual score in status idle. */
    public static AdaptiveAccrualScore newAdaptiveAccrualScore(String code, String name) {
        return new AdaptiveAccrualScore(code, name, 0, 0, "", 0, "", 0, AdaptiveAccrualScoreStatus.IDLE);
    }
}
