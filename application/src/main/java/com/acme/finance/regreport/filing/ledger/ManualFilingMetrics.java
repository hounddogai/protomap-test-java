package com.acme.finance.regreport.filing.ledger;

public final class ManualFilingMetrics {
    private ManualFilingMetrics() {}

    /** Starts a manual filing metric in status created. */
    public static ManualFilingMetric newManualFilingMetric(String code, String name) {
        return new ManualFilingMetric(code, name, 0.0, "", "", "", 0.0, 0.0, ManualFilingMetricStatus.CREATED);
    }
}
