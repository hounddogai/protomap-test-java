package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public final class BatchedReconciliationCycles {
    private BatchedReconciliationCycles() {}

    /** Starts a batched reconciliation cycle in status new. */
    public static BatchedReconciliationCycle newBatchedReconciliationCycle(String code, String label) {
        return new BatchedReconciliationCycle(code, label, "", "", 0, "", BatchedReconciliationCycleStatus.NEW);
    }
}
