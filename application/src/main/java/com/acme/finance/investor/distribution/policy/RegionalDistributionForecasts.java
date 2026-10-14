package com.acme.finance.investor.distribution.policy;

public final class RegionalDistributionForecasts {
    private RegionalDistributionForecasts() {}

    /** Starts a regional distribution forecast in status new. */
    public static RegionalDistributionForecast newRegionalDistributionForecast(String code, String title) {
        return new RegionalDistributionForecast(
                code,
                title,
                0,
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                RegionalDistributionForecastStatus.NEW);
    }
}
