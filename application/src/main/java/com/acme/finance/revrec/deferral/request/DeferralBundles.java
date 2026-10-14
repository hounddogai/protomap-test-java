package com.acme.finance.revrec.deferral.request;

public final class DeferralBundles {
    private DeferralBundles() {}

    /** Starts a deferral bundle in status draft. */
    public static DeferralBundle newDeferralBundle(String code, String label) {
        return new DeferralBundle(code, label, "", "", "", 0.0, 0, "", 0.0, DeferralBundleStatus.DRAFT);
    }
}
