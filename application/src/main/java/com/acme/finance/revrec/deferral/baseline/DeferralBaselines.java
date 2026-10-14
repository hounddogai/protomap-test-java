package com.acme.finance.revrec.deferral.baseline;

public final class DeferralBaselines {
    private DeferralBaselines() {}

    /** Starts a deferral baseline in status new. */
    public static DeferralBaseline newDeferralBaseline(String code, String name) {
        return new DeferralBaseline(code, name, 0, 0, false, "", DeferralBaselineStatus.NEW);
    }
}
