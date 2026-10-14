package com.acme.finance.regreport.filing.tier;

public final class PrimaryFilingMetrics {
    private PrimaryFilingMetrics() {}

    /** Starts a primary filing metric in status open. */
    public static PrimaryFilingMetric newPrimaryFilingMetric(String code, String title) {
        return new PrimaryFilingMetric(code, title, 0.0, 0, 0.0, 0, false, 0.0, PrimaryFilingMetricStatus.OPEN);
    }
}
