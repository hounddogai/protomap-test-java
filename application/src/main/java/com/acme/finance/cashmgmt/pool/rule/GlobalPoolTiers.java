package com.acme.finance.cashmgmt.pool.rule;

public final class GlobalPoolTiers {
    private GlobalPoolTiers() {}

    /** Starts a global pool tier in status proposed. */
    public static GlobalPoolTier newGlobalPoolTier(String code, String label) {
        return new GlobalPoolTier(code, label, 0, "", "", 0, "", "", false, GlobalPoolTierStatus.PROPOSED);
    }
}
