package com.acme.finance.fpna.variance.metric;

public final class VarianceMetrics {
    private VarianceMetrics() {}

    /** Starts a variance metric in status draft. */
    public static VarianceMetric newVarianceMetric(String code, String label) {
        return new VarianceMetric(code, label, "", 0.0, 0.0, 0.0, 0.0, 0, "", 0, VarianceMetricStatus.DRAFT);
    }
}
