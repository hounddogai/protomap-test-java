package com.acme.finance.leasing.renewal.tier;

public final class RenewalTiers {
    private RenewalTiers() {}

    /** Starts a renewal tier in status requested. */
    public static RenewalTier newRenewalTier(String code, String label) {
        return new RenewalTier(code, label, 0, 0, 0.0, 0.0, "", "", 0.0, RenewalTierStatus.REQUESTED);
    }
}
