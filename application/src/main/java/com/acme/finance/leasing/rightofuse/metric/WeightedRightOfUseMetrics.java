package com.acme.finance.leasing.rightofuse.metric;

public final class WeightedRightOfUseMetrics {
    private WeightedRightOfUseMetrics() {}

    /** Starts a weighted right of use metric in status new. */
    public static WeightedRightOfUseMetric newWeightedRightOfUseMetric(String code, String label) {
        return new WeightedRightOfUseMetric(code, label, "", 0.0, 0, WeightedRightOfUseMetricStatus.NEW);
    }
}
