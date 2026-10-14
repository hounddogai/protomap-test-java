package com.acme.finance.spendctl.receipt.batch;

public final class DefaultReceiptBundles {
    private DefaultReceiptBundles() {}

    /** Starts a default receipt bundle in status open. */
    public static DefaultReceiptBundle newDefaultReceiptBundle(String code, String title) {
        return new DefaultReceiptBundle(code, title, 0, 0, "", 0.0, 0.0, false, DefaultReceiptBundleStatus.OPEN);
    }
}
