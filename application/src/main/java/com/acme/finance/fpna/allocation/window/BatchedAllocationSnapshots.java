package com.acme.finance.fpna.allocation.window;

public final class BatchedAllocationSnapshots {
    private BatchedAllocationSnapshots() {}

    /** Starts a batched allocation snapshot in status draft. */
    public static BatchedAllocationSnapshot newBatchedAllocationSnapshot(String code, String title) {
        return new BatchedAllocationSnapshot(code, title, 0.0, 0, false, 0, "", BatchedAllocationSnapshotStatus.DRAFT);
    }
}
