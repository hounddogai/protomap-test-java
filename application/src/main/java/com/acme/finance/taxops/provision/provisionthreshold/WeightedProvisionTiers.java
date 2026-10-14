package com.acme.finance.taxops.provision.provisionthreshold;

public final class WeightedProvisionTiers {
    private WeightedProvisionTiers() {}

    /** Starts a weighted provision tier in status requested. */
    public static WeightedProvisionTier newWeightedProvisionTier(String code, String label) {
        return new WeightedProvisionTier(
                code,
                label,
                0.0,
                0.0,
                0.0,
                "",
                0,
                0,
                "",
                0.0,
                false,
                WeightedProvisionTierStatus.REQUESTED);
    }
}
