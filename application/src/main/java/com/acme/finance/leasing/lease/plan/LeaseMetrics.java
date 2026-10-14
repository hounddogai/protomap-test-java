package com.acme.finance.leasing.lease.plan;

public final class LeaseMetrics {
    private LeaseMetrics() {}

    /** Starts a lease metric in status draft. */
    public static LeaseMetric newLeaseMetric(String code, String title) {
        return new LeaseMetric(code, title, 0.0, "", 0.0, 0.0, 0.0, LeaseMetricStatus.DRAFT);
    }
}
