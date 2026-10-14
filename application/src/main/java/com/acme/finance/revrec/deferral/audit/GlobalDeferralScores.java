package com.acme.finance.revrec.deferral.audit;

public final class GlobalDeferralScores {
    private GlobalDeferralScores() {}

    /** Starts a global deferral score in status draft. */
    public static GlobalDeferralScore newGlobalDeferralScore(String code, String label) {
        return new GlobalDeferralScore(code, label, 0, "", 0, 0.0, 0.0, GlobalDeferralScoreStatus.DRAFT);
    }
}
