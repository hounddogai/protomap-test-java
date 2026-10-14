package com.acme.finance.revrec.deferral.window;

public final class DeferralTiers {
    private DeferralTiers() {}

    /** Starts a deferral tier in status planned. */
    public static DeferralTier newDeferralTier(String code, String title) {
        return new DeferralTier(code, title, "", 0.0, 0, "", DeferralTierStatus.PLANNED);
    }
}
