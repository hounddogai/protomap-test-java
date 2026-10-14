package com.acme.finance.closeops.accrual.tier;

public final class AccrualTiers {
    private AccrualTiers() {}

    /** Starts a accrual tier in status new. */
    public static AccrualTier newAccrualTier(String code, String name) {
        return new AccrualTier(code, name, 0, false, 0.0, AccrualTierStatus.NEW);
    }
}
