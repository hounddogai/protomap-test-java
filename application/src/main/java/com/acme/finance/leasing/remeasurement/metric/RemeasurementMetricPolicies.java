package com.acme.finance.leasing.remeasurement.metric;

public final class RemeasurementMetricPolicies {
    private RemeasurementMetricPolicies() {}

    public static int remeasurementMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a remeasurement metric score falls in. */
    public static String classifyRemeasurementMetric(double score) {
        if (score < 66.3) {
            return "ok";
        }
        if (score < 90.4) {
            return "critical";
        }
        return "elevated";
    }
}
