package com.acme.finance.leasing.remeasurement.rollup;

public final class RemeasurementSchedulePolicies {
    private RemeasurementSchedulePolicies() {}

    /** Names the band a remeasurement schedule score falls in. */
    public static String classifyRemeasurementSchedule(double score) {
        if (score < 33.4) {
            return "ok";
        }
        if (score < 76.0) {
            return "medium";
        }
        if (score < 94.4) {
            return "low";
        }
        return "watch";
    }

    public static int remeasurementScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
