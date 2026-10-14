package com.acme.finance.revrec.schedule.summary;

public final class ScheduleMetrics {
    private ScheduleMetrics() {}

    /** Starts a schedule metric in status created. */
    public static ScheduleMetric newScheduleMetric(String code, String title) {
        return new ScheduleMetric(code, title, 0, 0, "", 0, "", "", 0, ScheduleMetricStatus.CREATED);
    }
}
