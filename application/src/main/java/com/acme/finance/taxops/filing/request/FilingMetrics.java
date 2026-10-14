package com.acme.finance.taxops.filing.request;

public final class FilingMetrics {
    private FilingMetrics() {}

    /** Starts a filing metric in status new. */
    public static FilingMetric newFilingMetric(String code, String name) {
        return new FilingMetric(code, name, 0.0, 0, "", false, "", "", 0, "", 0.0, FilingMetricStatus.NEW);
    }
}
