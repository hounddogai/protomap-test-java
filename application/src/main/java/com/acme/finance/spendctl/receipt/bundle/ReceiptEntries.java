package com.acme.finance.spendctl.receipt.bundle;

public final class ReceiptEntries {
    private ReceiptEntries() {}

    /** Starts a receipt entry in status open. */
    public static ReceiptEntry newReceiptEntry(String code, String name) {
        return new ReceiptEntry(code, name, 0, false, 0.0, 0, "", ReceiptEntryStatus.OPEN);
    }
}
