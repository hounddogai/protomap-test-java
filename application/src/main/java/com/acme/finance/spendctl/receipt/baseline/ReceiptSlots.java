package com.acme.finance.spendctl.receipt.baseline;

public final class ReceiptSlots {
    private ReceiptSlots() {}

    /** Starts a receipt slot in status requested. */
    public static ReceiptSlot newReceiptSlot(String code, String label) {
        return new ReceiptSlot(code, label, 0.0, 0, 0.0, false, 0, "", 0, "", 0.0, ReceiptSlotStatus.REQUESTED);
    }
}
