package com.acme.finance.spendctl.receipt.receiptallocation;

public final class BatchedReceiptAllocations {
    private BatchedReceiptAllocations() {}

    /** Starts a batched receipt allocation in status created. */
    public static BatchedReceiptAllocation newBatchedReceiptAllocation(String code, String name) {
        return new BatchedReceiptAllocation(
                code,
                name,
                0,
                "",
                0,
                0.0,
                "",
                0,
                "",
                "",
                "",
                BatchedReceiptAllocationStatus.CREATED);
    }
}
