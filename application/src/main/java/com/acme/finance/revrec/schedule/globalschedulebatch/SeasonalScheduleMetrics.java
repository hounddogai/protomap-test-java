package com.acme.finance.revrec.schedule.globalschedulebatch;

public final class SeasonalScheduleMetrics {
    private SeasonalScheduleMetrics() {}

    /** Starts a seasonal schedule metric in status new. */
    public static SeasonalScheduleMetric newSeasonalScheduleMetric(String code, String name) {
        return new SeasonalScheduleMetric(code, name, 0, 0, "", 0, 0, SeasonalScheduleMetricStatus.NEW);
    }
}
