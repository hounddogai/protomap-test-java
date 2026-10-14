package com.acme.finance.cashmgmt.forecast.plan;

import java.util.HashMap;

public final class ForecastMetrics {
    private ForecastMetrics() {}

    /** Starts a forecast metric in status draft. */
    public static ForecastMetric newForecastMetric(String code, String name) {
        return new ForecastMetric(
                code,
                name,
                0.0,
                "",
                new HashMap<>(),
                0.0,
                "",
                0,
                0.0,
                "",
                0.0,
                ForecastMetricStatus.DRAFT);
    }
}
