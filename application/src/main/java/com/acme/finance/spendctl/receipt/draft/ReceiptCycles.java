package com.acme.finance.spendctl.receipt.draft;

public final class ReceiptCycles {
    private ReceiptCycles() {}

    /** Starts a receipt cycle in status idle. */
    public static ReceiptCycle newReceiptCycle(String code, String label) {
        return new ReceiptCycle(code, label, false, 0.0, 0.0, 0.0, ReceiptCycleStatus.IDLE);
    }
}
