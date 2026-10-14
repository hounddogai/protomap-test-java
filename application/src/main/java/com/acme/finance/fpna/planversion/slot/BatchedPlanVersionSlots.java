package com.acme.finance.fpna.planversion.slot;

public final class BatchedPlanVersionSlots {
    private BatchedPlanVersionSlots() {}

    /** Starts a batched plan version slot in status planned. */
    public static BatchedPlanVersionSlot newBatchedPlanVersionSlot(String code, String name) {
        return new BatchedPlanVersionSlot(
                code,
                name,
                0.0,
                0.0,
                0.0,
                0,
                0.0,
                "",
                0.0,
                BatchedPlanVersionSlotStatus.PLANNED);
    }
}
