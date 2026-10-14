package com.acme.finance.revrec.performanceobligation.metric;

public final class PerformanceObligationMetrics {
    private PerformanceObligationMetrics() {}

    /** Starts a performance obligation metric in status planned. */
    public static PerformanceObligationMetric newPerformanceObligationMetric(String code, String title) {
        return new PerformanceObligationMetric(code, title, 0.0, 0, 0.0, 0, PerformanceObligationMetricStatus.PLANNED);
    }
}
