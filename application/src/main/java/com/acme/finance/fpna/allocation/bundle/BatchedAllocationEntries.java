package com.acme.finance.fpna.allocation.bundle;

public final class BatchedAllocationEntries {
    private BatchedAllocationEntries() {}

    /** Starts a batched allocation entry in status draft. */
    public static BatchedAllocationEntry newBatchedAllocationEntry(String code, String title) {
        return new BatchedAllocationEntry(
                code,
                title,
                "",
                "",
                0,
                false,
                0.0,
                0,
                0,
                "",
                BatchedAllocationEntryStatus.DRAFT);
    }
}
