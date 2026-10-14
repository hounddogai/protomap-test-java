package com.acme.finance.investor.capitalcall.forecast;

public final class CapitalCallMetrics {
    private CapitalCallMetrics() {}

    /** Starts a capital call metric in status requested. */
    public static CapitalCallMetric newCapitalCallMetric(String code, String label) {
        return new CapitalCallMetric(
                code,
                label,
                "",
                "",
                "",
                false,
                0.0,
                0,
                "",
                0.0,
                0.0,
                CapitalCallMetricStatus.REQUESTED);
    }
}
