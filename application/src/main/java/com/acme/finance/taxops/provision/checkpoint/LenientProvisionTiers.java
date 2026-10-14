package com.acme.finance.taxops.provision.checkpoint;

public final class LenientProvisionTiers {
    private LenientProvisionTiers() {}

    /** Starts a lenient provision tier in status new. */
    public static LenientProvisionTier newLenientProvisionTier(String code, String label) {
        return new LenientProvisionTier(code, label, 0.0, 0, 0, LenientProvisionTierStatus.NEW);
    }
}
