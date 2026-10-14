package com.acme.finance.cashmgmt.forecast.agreement;

public final class SeasonalForecastMetrics {
    private SeasonalForecastMetrics() {}

    /** Starts a seasonal forecast metric in status new. */
    public static SeasonalForecastMetric newSeasonalForecastMetric(String code, String label) {
        return new SeasonalForecastMetric(code, label, 0, 0.0, "", "", SeasonalForecastMetricStatus.NEW);
    }
}
