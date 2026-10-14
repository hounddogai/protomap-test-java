package com.acme.finance.investor.distribution.threshold;

public final class DistributionMetrics {
    private DistributionMetrics() {}

    /** Starts a distribution metric in status planned. */
    public static DistributionMetric newDistributionMetric(String code, String name) {
        return new DistributionMetric(code, name, 0.0, "", 0, 0, DistributionMetricStatus.PLANNED);
    }
}
