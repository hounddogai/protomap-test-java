package com.acme.finance.investor.capitalcall.template;

public final class WeightedCapitalCallTiers {
    private WeightedCapitalCallTiers() {}

    /** Starts a weighted capital call tier in status open. */
    public static WeightedCapitalCallTier newWeightedCapitalCallTier(String code, String label) {
        return new WeightedCapitalCallTier(code, label, 0.0, "", 0, "", "", WeightedCapitalCallTierStatus.OPEN);
    }
}
