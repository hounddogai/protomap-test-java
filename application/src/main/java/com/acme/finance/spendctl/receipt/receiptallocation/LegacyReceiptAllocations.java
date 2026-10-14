package com.acme.finance.spendctl.receipt.receiptallocation;

public final class LegacyReceiptAllocations {
    private LegacyReceiptAllocations() {}

    /** Starts a legacy receipt allocation in status created. */
    public static LegacyReceiptAllocation newLegacyReceiptAllocation(String code, String label) {
        return new LegacyReceiptAllocation(
                code,
                label,
                0,
                0,
                false,
                false,
                0.0,
                "",
                0.0,
                LegacyReceiptAllocationStatus.CREATED);
    }
}
