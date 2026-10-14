package com.acme.finance.taxops.taxlot.allocation;

public final class BatchedTaxLotAllocations {
    private BatchedTaxLotAllocations() {}

    /** Starts a batched tax lot allocation in status created. */
    public static BatchedTaxLotAllocation newBatchedTaxLotAllocation(String code, String name) {
        return new BatchedTaxLotAllocation(
                code,
                name,
                0,
                0.0,
                0,
                0.0,
                0.0,
                "",
                0.0,
                BatchedTaxLotAllocationStatus.CREATED);
    }
}
