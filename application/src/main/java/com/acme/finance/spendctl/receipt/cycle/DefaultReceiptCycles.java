package com.acme.finance.spendctl.receipt.cycle;

public final class DefaultReceiptCycles {
    private DefaultReceiptCycles() {}

    /** Starts a default receipt cycle in status draft. */
    public static DefaultReceiptCycle newDefaultReceiptCycle(String code, String label) {
        return new DefaultReceiptCycle(code, label, false, 0, 0.0, 0.0, DefaultReceiptCycleStatus.DRAFT);
    }
}
