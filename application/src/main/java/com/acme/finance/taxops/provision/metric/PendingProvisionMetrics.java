package com.acme.finance.taxops.provision.metric;

public final class PendingProvisionMetrics {
    private PendingProvisionMetrics() {}

    /** Starts a pending provision metric in status proposed. */
    public static PendingProvisionMetric newPendingProvisionMetric(String code, String name) {
        return new PendingProvisionMetric(code, name, false, 0.0, 0, "", PendingProvisionMetricStatus.PROPOSED);
    }
}
