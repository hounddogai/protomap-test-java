package com.acme.finance.closeops.reconciliation.checkpoint;

public final class ReconciliationLedgers {
    private ReconciliationLedgers() {}

    /** Starts a reconciliation ledger in status planned. */
    public static ReconciliationLedger newReconciliationLedger(String code, String name) {
        return new ReconciliationLedger(code, name, 0.0, 0.0, "", 0, 0.0, false, ReconciliationLedgerStatus.PLANNED);
    }
}
