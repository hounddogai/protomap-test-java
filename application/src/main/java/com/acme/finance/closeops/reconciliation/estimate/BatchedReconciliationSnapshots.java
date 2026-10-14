package com.acme.finance.closeops.reconciliation.estimate;

public final class BatchedReconciliationSnapshots {
    private BatchedReconciliationSnapshots() {}

    /** Starts a batched reconciliation snapshot in status requested. */
    public static BatchedReconciliationSnapshot newBatchedReconciliationSnapshot(String code, String name) {
        return new BatchedReconciliationSnapshot(
                code,
                name,
                "",
                false,
                false,
                false,
                0.0,
                0.0,
                BatchedReconciliationSnapshotStatus.REQUESTED);
    }
}
