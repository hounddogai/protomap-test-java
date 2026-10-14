package com.acme.finance.investor.distribution.target;

public final class FallbackDistributionVariances {
    private FallbackDistributionVariances() {}

    /** Starts a fallback distribution variance in status idle. */
    public static FallbackDistributionVariance newFallbackDistributionVariance(String code, String name) {
        return new FallbackDistributionVariance(
                code,
                name,
                false,
                0.0,
                0,
                0.0,
                "",
                0.0,
                FallbackDistributionVarianceStatus.IDLE);
    }
}
