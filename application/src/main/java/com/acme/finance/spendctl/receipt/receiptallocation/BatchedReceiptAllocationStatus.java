package com.acme.finance.spendctl.receipt.receiptallocation;

/** Where a batched receipt allocation is in its life cycle. */
public enum BatchedReceiptAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedReceiptAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
