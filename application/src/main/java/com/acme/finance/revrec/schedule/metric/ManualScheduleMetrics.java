package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;

public final class ManualScheduleMetrics {
    private ManualScheduleMetrics() {}

    /** Starts a manual schedule metric in status draft. */
    public static ManualScheduleMetric newManualScheduleMetric(String code, String label) {
        return new ManualScheduleMetric(
                code,
                label,
                "",
                new ArrayList<>(),
                "",
                "",
                "",
                0.0,
                ManualScheduleMetricStatus.DRAFT);
    }
}
