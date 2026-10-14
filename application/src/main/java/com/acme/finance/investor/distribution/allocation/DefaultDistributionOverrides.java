package com.acme.finance.investor.distribution.allocation;

public final class DefaultDistributionOverrides {
    private DefaultDistributionOverrides() {}

    /** Starts a default distribution override in status new. */
    public static DefaultDistributionOverride newDefaultDistributionOverride(String code, String label) {
        return new DefaultDistributionOverride(
                code,
                label,
                0.0,
                0,
                0.0,
                0.0,
                "",
                0,
                0,
                0.0,
                DefaultDistributionOverrideStatus.NEW);
    }
}
