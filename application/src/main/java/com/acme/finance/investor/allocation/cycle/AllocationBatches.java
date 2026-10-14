package com.acme.finance.investor.allocation.cycle;

public final class AllocationBatches {
    private AllocationBatches() {}

    /** Starts a allocation batch in status requested. */
    public static AllocationBatch newAllocationBatch(String code, String name) {
        return new AllocationBatch(code, name, 0.0, "", 0, AllocationBatchStatus.REQUESTED);
    }
}
