package com.acme.finance.fpna.variance.variancedraft;

public final class CappedVarianceMetrics {
    private CappedVarianceMetrics() {}

    /** Starts a capped variance metric in status idle. */
    public static CappedVarianceMetric newCappedVarianceMetric(String code, String label) {
        return new CappedVarianceMetric(code, label, "", 0, 0.0, CappedVarianceMetricStatus.IDLE);
    }
}
