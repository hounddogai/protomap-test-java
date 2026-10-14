package com.acme.finance.spendctl.receipt.bundle;

public final class ReceiptBundles {
    private ReceiptBundles() {}

    /** Starts a receipt bundle in status open. */
    public static ReceiptBundle newReceiptBundle(String code, String label) {
        return new ReceiptBundle(code, label, "", "", false, 0.0, ReceiptBundleStatus.OPEN);
    }
}
