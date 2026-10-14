package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;

public final class StrictForecastMetrics {
    private StrictForecastMetrics() {}

    /** Starts a strict forecast metric in status created. */
    public static StrictForecastMetric newStrictForecastMetric(String code, String title) {
        return new StrictForecastMetric(
                code,
                title,
                "",
                0.0,
                new ArrayList<>(),
                "",
                0,
                "",
                0,
                "",
                StrictForecastMetricStatus.CREATED);
    }
}
