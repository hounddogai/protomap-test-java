package com.acme.finance.investor.distribution.slot;

public final class DistributionPreferences {
    private DistributionPreferences() {}

    /** Starts a distribution preference in status proposed. */
    public static DistributionPreference newDistributionPreference(String code, String label) {
        return new DistributionPreference(
                code,
                label,
                0,
                0.0,
                0.0,
                "",
                false,
                "",
                0,
                0.0,
                DistributionPreferenceStatus.PROPOSED);
    }
}
