package com.acme.finance.closeops.reconciliation.rollup;

public final class ReconciliationBaselines {
    private ReconciliationBaselines() {}

    /** Starts a reconciliation baseline in status idle. */
    public static ReconciliationBaseline newReconciliationBaseline(String code, String name) {
        return new ReconciliationBaseline(code, name, 0, 0.0, false, 0.0, ReconciliationBaselineStatus.IDLE);
    }
}
