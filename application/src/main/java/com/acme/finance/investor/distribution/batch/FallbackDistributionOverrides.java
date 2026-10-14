package com.acme.finance.investor.distribution.batch;

public final class FallbackDistributionOverrides {
    private FallbackDistributionOverrides() {}

    /** Starts a fallback distribution override in status created. */
    public static FallbackDistributionOverride newFallbackDistributionOverride(String code, String title) {
        return new FallbackDistributionOverride(
                code,
                title,
                0.0,
                0,
                0,
                0.0,
                0,
                0,
                "",
                0,
                "",
                FallbackDistributionOverrideStatus.CREATED);
    }
}
