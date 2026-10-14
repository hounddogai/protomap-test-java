package com.acme.finance.spendctl.receipt.receiptallocation;

/** Where a legacy receipt allocation is in its life cycle. */
public enum LegacyReceiptAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyReceiptAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
