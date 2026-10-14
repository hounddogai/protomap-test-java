package com.acme.finance.revrec.deferral.tier;

public final class DeferralThresholds {
    private DeferralThresholds() {}

    /** Starts a deferral threshold in status requested. */
    public static DeferralThreshold newDeferralThreshold(String code, String title) {
        return new DeferralThreshold(code, title, "", "", 0.0, DeferralThresholdStatus.REQUESTED);
    }
}
