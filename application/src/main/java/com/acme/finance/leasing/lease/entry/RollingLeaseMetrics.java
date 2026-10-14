package com.acme.finance.leasing.lease.entry;

public final class RollingLeaseMetrics {
    private RollingLeaseMetrics() {}

    /** Starts a rolling lease metric in status requested. */
    public static RollingLeaseMetric newRollingLeaseMetric(String code, String title) {
        return new RollingLeaseMetric(
                code,
                title,
                0.0,
                0,
                0,
                0.0,
                "",
                0,
                false,
                false,
                RollingLeaseMetricStatus.REQUESTED);
    }
}
