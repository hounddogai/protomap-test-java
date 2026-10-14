package com.acme.finance.closeops.reconciliation.rollup;

public final class ReconciliationVariances {
    private ReconciliationVariances() {}

    /** Starts a reconciliation variance in status requested. */
    public static ReconciliationVariance newReconciliationVariance(String code, String label) {
        return new ReconciliationVariance(code, label, 0, 0, 0.0, 0.0, false, ReconciliationVarianceStatus.REQUESTED);
    }
}
