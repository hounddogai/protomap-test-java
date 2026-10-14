package com.acme.finance.closeops.reconciliation.metric;

public final class ReconciliationMetrics {
    private ReconciliationMetrics() {}

    /** Starts a reconciliation metric in status requested. */
    public static ReconciliationMetric newReconciliationMetric(String code, String label) {
        return new ReconciliationMetric(code, label, 0.0, 0, 0.0, 0, 0, "", ReconciliationMetricStatus.REQUESTED);
    }
}
