package com.acme.finance.closeops.consolidation.reservation;

public final class BatchedConsolidationSnapshots {
    private BatchedConsolidationSnapshots() {}

    /** Starts a batched consolidation snapshot in status draft. */
    public static BatchedConsolidationSnapshot newBatchedConsolidationSnapshot(String code, String label) {
        return new BatchedConsolidationSnapshot(
                code,
                label,
                0.0,
                0.0,
                "",
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                BatchedConsolidationSnapshotStatus.DRAFT);
    }
}
