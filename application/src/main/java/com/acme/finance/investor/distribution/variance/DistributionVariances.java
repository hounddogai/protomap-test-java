package com.acme.finance.investor.distribution.variance;

public final class DistributionVariances {
    private DistributionVariances() {}

    /** Starts a distribution variance in status open. */
    public static DistributionVariance newDistributionVariance(String code, String name) {
        return new DistributionVariance(code, name, 0, "", 0, 0.0, 0, "", "", DistributionVarianceStatus.OPEN);
    }
}
