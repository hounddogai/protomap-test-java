package com.acme.finance.fpna.allocation.window;

public final class BatchedAllocationGroups {
    private BatchedAllocationGroups() {}

    /** Starts a batched allocation group in status planned. */
    public static BatchedAllocationGroup newBatchedAllocationGroup(String code, String label) {
        return new BatchedAllocationGroup(code, label, 0.0, "", 0.0, BatchedAllocationGroupStatus.PLANNED);
    }
}
