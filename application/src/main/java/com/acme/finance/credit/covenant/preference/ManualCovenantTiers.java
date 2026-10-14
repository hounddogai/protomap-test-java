package com.acme.finance.credit.covenant.preference;

public final class ManualCovenantTiers {
    private ManualCovenantTiers() {}

    /** Starts a manual covenant tier in status proposed. */
    public static ManualCovenantTier newManualCovenantTier(String code, String name) {
        return new ManualCovenantTier(code, name, 0.0, 0, 0.0, ManualCovenantTierStatus.PROPOSED);
    }
}
