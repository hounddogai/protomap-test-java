package com.acme.finance.revrec.deferral.tier;

public final class DeferralAdjustments {
    private DeferralAdjustments() {}

    /** Starts a deferral adjustment in status idle. */
    public static DeferralAdjustment newDeferralAdjustment(String code, String title) {
        return new DeferralAdjustment(code, title, 0, 0.0, 0.0, 0, DeferralAdjustmentStatus.IDLE);
    }
}
