package com.acme.finance.spendctl.receipt.allocation;

public final class ReceiptAllocations {
    private ReceiptAllocations() {}

    /** Starts a receipt allocation in status idle. */
    public static ReceiptAllocation newReceiptAllocation(String code, String title) {
        return new ReceiptAllocation(code, title, 0, false, "", "", "", 0, 0, "", ReceiptAllocationStatus.IDLE);
    }
}
