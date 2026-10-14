package com.acme.finance.revrec.deferral.tier;

public final class CappedDeferralTiers {
    private CappedDeferralTiers() {}

    /** Starts a capped deferral tier in status requested. */
    public static CappedDeferralTier newCappedDeferralTier(String code, String label) {
        return new CappedDeferralTier(code, label, 0.0, "", false, CappedDeferralTierStatus.REQUESTED);
    }
}
