package com.acme.finance.cashmgmt.forecast.manifest;

public final class TieredForecastMetrics {
    private TieredForecastMetrics() {}

    /** Starts a tiered forecast metric in status created. */
    public static TieredForecastMetric newTieredForecastMetric(String code, String name) {
        return new TieredForecastMetric(
                code,
                name,
                "",
                false,
                0.0,
                0.0,
                "",
                0.0,
                false,
                0,
                "",
                TieredForecastMetricStatus.CREATED);
    }
}
