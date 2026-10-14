package com.acme.finance.revrec.deferral.assignment;

public final class FallbackDeferralBundles {
    private FallbackDeferralBundles() {}

    /** Starts a fallback deferral bundle in status new. */
    public static FallbackDeferralBundle newFallbackDeferralBundle(String code, String title) {
        return new FallbackDeferralBundle(code, title, 0, 0.0, "", 0, 0.0, false, FallbackDeferralBundleStatus.NEW);
    }
}
