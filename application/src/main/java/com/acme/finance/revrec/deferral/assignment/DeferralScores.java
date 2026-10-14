package com.acme.finance.revrec.deferral.assignment;

public final class DeferralScores {
    private DeferralScores() {}

    /** Starts a deferral score in status draft. */
    public static DeferralScore newDeferralScore(String code, String name) {
        return new DeferralScore(code, name, 0, 0, "", 0.0, 0, "", 0, "", DeferralScoreStatus.DRAFT);
    }
}
