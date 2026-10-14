package com.acme.finance.investor.capitalcall.variance;

public final class AdaptiveCapitalCallVariances {
    private AdaptiveCapitalCallVariances() {}

    /** Starts a adaptive capital call variance in status created. */
    public static AdaptiveCapitalCallVariance newAdaptiveCapitalCallVariance(String code, String label) {
        return new AdaptiveCapitalCallVariance(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                "",
                0,
                0,
                "",
                0,
                AdaptiveCapitalCallVarianceStatus.CREATED);
    }
}
