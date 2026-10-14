package com.acme.finance.fpna.driver.tier;

public final class WeightedDriverTiers {
    private WeightedDriverTiers() {}

    /** Starts a weighted driver tier in status requested. */
    public static WeightedDriverTier newWeightedDriverTier(String code, String title) {
        return new WeightedDriverTier(code, title, "", "", 0.0, "", 0.0, "", WeightedDriverTierStatus.REQUESTED);
    }
}
