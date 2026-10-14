package com.acme.finance.fpna.driver.metric;

public final class DriverMetrics {
    private DriverMetrics() {}

    /** Starts a driver metric in status draft. */
    public static DriverMetric newDriverMetric(String code, String title) {
        return new DriverMetric(code, title, 0.0, 0.0, 0, 0.0, 0.0, 0.0, 0.0, 0, DriverMetricStatus.DRAFT);
    }
}
