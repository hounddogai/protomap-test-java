package com.acme.finance.regreport.filing.metric;

public final class RollingFilingMetrics {
    private RollingFilingMetrics() {}

    /** Starts a rolling filing metric in status idle. */
    public static RollingFilingMetric newRollingFilingMetric(String code, String name) {
        return new RollingFilingMetric(code, name, false, 0, "", RollingFilingMetricStatus.IDLE);
    }
}
