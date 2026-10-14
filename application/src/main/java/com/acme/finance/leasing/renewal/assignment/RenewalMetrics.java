package com.acme.finance.leasing.renewal.assignment;

public final class RenewalMetrics {
    private RenewalMetrics() {}

    /** Starts a renewal metric in status draft. */
    public static RenewalMetric newRenewalMetric(String code, String title) {
        return new RenewalMetric(code, title, 0.0, 0, "", 0.0, 0.0, 0.0, "", "", RenewalMetricStatus.DRAFT);
    }
}
