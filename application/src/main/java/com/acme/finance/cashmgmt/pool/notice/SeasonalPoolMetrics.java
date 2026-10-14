package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;

public final class SeasonalPoolMetrics {
    private SeasonalPoolMetrics() {}

    /** Starts a seasonal pool metric in status new. */
    public static SeasonalPoolMetric newSeasonalPoolMetric(String code, String label) {
        return new SeasonalPoolMetric(
                code,
                label,
                new ArrayList<>(),
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                0.0,
                SeasonalPoolMetricStatus.NEW);
    }
}
