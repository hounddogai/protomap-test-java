package com.acme.finance.regreport.filing.rule;

public final class FilingMetrics {
    private FilingMetrics() {}

    /** Starts a filing metric in status new. */
    public static FilingMetric newFilingMetric(String code, String title) {
        return new FilingMetric(code, title, "", "", 0, "", 0.0, "", FilingMetricStatus.NEW);
    }
}
