package com.acme.finance.closeops.reconciliation.rollup;

public final class ReconciliationRollups {
    private ReconciliationRollups() {}

    /** Starts a reconciliation rollup in status idle. */
    public static ReconciliationRollup newReconciliationRollup(String code, String label) {
        return new ReconciliationRollup(code, label, "", "", "", 0, "", ReconciliationRollupStatus.IDLE);
    }
}
