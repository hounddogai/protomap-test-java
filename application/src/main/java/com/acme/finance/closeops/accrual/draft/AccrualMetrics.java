package com.acme.finance.closeops.accrual.draft;

public final class AccrualMetrics {
    private AccrualMetrics() {}

    /** Starts a accrual metric in status new. */
    public static AccrualMetric newAccrualMetric(String code, String title) {
        return new AccrualMetric(code, title, "", 0, "", 0, 0.0, 0.0, 0, false, AccrualMetricStatus.NEW);
    }
}
