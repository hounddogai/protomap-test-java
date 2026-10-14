package com.acme.finance.credit.covenant.tier;

public final class WeightedCovenantTiers {
    private WeightedCovenantTiers() {}

    /** Starts a weighted covenant tier in status draft. */
    public static WeightedCovenantTier newWeightedCovenantTier(String code, String label) {
        return new WeightedCovenantTier(code, label, 0, "", "", 0.0, 0.0, WeightedCovenantTierStatus.DRAFT);
    }
}
