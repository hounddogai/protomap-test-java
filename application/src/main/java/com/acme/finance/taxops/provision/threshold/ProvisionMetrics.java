package com.acme.finance.taxops.provision.threshold;

public final class ProvisionMetrics {
    private ProvisionMetrics() {}

    /** Starts a provision metric in status open. */
    public static ProvisionMetric newProvisionMetric(String code, String label) {
        return new ProvisionMetric(code, label, "", 0.0, "", ProvisionMetricStatus.OPEN);
    }
}
