package com.acme.finance.closeops.periodclose.score;

public final class AdaptivePeriodCloseScores {
    private AdaptivePeriodCloseScores() {}

    /** Starts a adaptive period close score in status idle. */
    public static AdaptivePeriodCloseScore newAdaptivePeriodCloseScore(String code, String name) {
        return new AdaptivePeriodCloseScore(code, name, 0.0, 0, "", AdaptivePeriodCloseScoreStatus.IDLE);
    }
}
