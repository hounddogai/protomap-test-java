package com.acme.finance.investor.distribution.allocation;

public final class RollingDistributionVariances {
    private RollingDistributionVariances() {}

    /** Starts a rolling distribution variance in status draft. */
    public static RollingDistributionVariance newRollingDistributionVariance(String code, String label) {
        return new RollingDistributionVariance(
                code,
                label,
                "",
                "",
                "",
                "",
                0.0,
                false,
                0.0,
                0,
                RollingDistributionVarianceStatus.DRAFT);
    }
}
