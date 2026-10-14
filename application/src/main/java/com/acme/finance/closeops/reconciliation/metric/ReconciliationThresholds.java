package com.acme.finance.closeops.reconciliation.metric;

public final class ReconciliationThresholds {
    private ReconciliationThresholds() {}

    /** Starts a reconciliation threshold in status draft. */
    public static ReconciliationThreshold newReconciliationThreshold(String code, String title) {
        return new ReconciliationThreshold(code, title, 0.0, 0.0, "", 0.0, "", ReconciliationThresholdStatus.DRAFT);
    }
}
