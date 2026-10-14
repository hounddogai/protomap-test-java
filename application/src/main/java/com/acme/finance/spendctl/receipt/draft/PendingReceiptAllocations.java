package com.acme.finance.spendctl.receipt.draft;

public final class PendingReceiptAllocations {
    private PendingReceiptAllocations() {}

    /** Starts a pending receipt allocation in status draft. */
    public static PendingReceiptAllocation newPendingReceiptAllocation(String code, String title) {
        return new PendingReceiptAllocation(code, title, 0, 0.0, "", 0, PendingReceiptAllocationStatus.DRAFT);
    }
}
