package com.acme.finance.cashmgmt.pool.segment;

public final class BatchedPoolSlots {
    private BatchedPoolSlots() {}

    /** Starts a batched pool slot in status created. */
    public static BatchedPoolSlot newBatchedPoolSlot(String code, String label) {
        return new BatchedPoolSlot(code, label, false, 0.0, "", "", BatchedPoolSlotStatus.CREATED);
    }
}
