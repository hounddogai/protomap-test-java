package com.acme.finance.cashmgmt.pool.metric;

public final class PoolMetrics {
    private PoolMetrics() {}

    /** Starts a pool metric in status draft. */
    public static PoolMetric newPoolMetric(String code, String label) {
        return new PoolMetric(code, label, 0, "", "", PoolMetricStatus.DRAFT);
    }
}
