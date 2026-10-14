package com.acme.finance.leasing.remeasurement.metric;

public final class RemeasurementMetrics {
    private RemeasurementMetrics() {}

    /** Starts a remeasurement metric in status open. */
    public static RemeasurementMetric newRemeasurementMetric(String code, String name) {
        return new RemeasurementMetric(code, name, false, "", 0.0, 0, "", 0, RemeasurementMetricStatus.OPEN);
    }
}
