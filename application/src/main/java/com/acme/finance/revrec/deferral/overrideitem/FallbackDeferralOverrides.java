package com.acme.finance.revrec.deferral.overrideitem;

public final class FallbackDeferralOverrides {
    private FallbackDeferralOverrides() {}

    /** Starts a fallback deferral override in status idle. */
    public static FallbackDeferralOverride newFallbackDeferralOverride(String code, String name) {
        return new FallbackDeferralOverride(code, name, 0, 0, "", "", 0, "", "", FallbackDeferralOverrideStatus.IDLE);
    }
}
