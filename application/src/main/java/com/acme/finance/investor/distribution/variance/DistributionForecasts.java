package com.acme.finance.investor.distribution.variance;

public final class DistributionForecasts {
    private DistributionForecasts() {}

    /** Starts a distribution forecast in status new. */
    public static DistributionForecast newDistributionForecast(String code, String name) {
        return new DistributionForecast(
                code,
                name,
                "",
                0.0,
                0,
                false,
                0.0,
                0.0,
                "",
                "",
                DistributionForecastStatus.NEW);
    }
}
