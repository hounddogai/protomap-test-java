package com.acme.finance.revrec.deferral.review;

public final class PrimaryDeferralTiers {
    private PrimaryDeferralTiers() {}

    /** Starts a primary deferral tier in status draft. */
    public static PrimaryDeferralTier newPrimaryDeferralTier(String code, String label) {
        return new PrimaryDeferralTier(code, label, 0, false, 0, 0.0, 0.0, PrimaryDeferralTierStatus.DRAFT);
    }
}
