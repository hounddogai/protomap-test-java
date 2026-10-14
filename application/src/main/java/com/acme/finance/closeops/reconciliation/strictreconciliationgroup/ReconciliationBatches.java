package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public final class ReconciliationBatches {
    private ReconciliationBatches() {}

    /** Starts a reconciliation batch in status requested. */
    public static ReconciliationBatch newReconciliationBatch(String code, String title) {
        return new ReconciliationBatch(code, title, "", 0, "", 0.0, 0.0, ReconciliationBatchStatus.REQUESTED);
    }
}
