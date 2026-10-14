package com.acme.finance.spendctl.receipt.score;

public final class ReceiptGroups {
    private ReceiptGroups() {}

    /** Starts a receipt group in status new. */
    public static ReceiptGroup newReceiptGroup(String code, String label) {
        return new ReceiptGroup(code, label, "", "", "", 0.0, 0.0, 0, ReceiptGroupStatus.NEW);
    }
}
