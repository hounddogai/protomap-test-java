package com.acme.finance.investor.distribution.profile;

public final class ScheduledDistributionForecasts {
    private ScheduledDistributionForecasts() {}

    /** Starts a scheduled distribution forecast in status new. */
    public static ScheduledDistributionForecast newScheduledDistributionForecast(String code, String title) {
        return new ScheduledDistributionForecast(
                code,
                title,
                "",
                "",
                0.0,
                0,
                false,
                false,
                "",
                "",
                ScheduledDistributionForecastStatus.NEW);
    }
}
