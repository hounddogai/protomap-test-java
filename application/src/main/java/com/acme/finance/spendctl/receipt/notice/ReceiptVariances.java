package com.acme.finance.spendctl.receipt.notice;

public final class ReceiptVariances {
    private ReceiptVariances() {}

    /** Starts a receipt variance in status draft. */
    public static ReceiptVariance newReceiptVariance(String code, String label) {
        return new ReceiptVariance(code, label, 0, false, "", 0.0, ReceiptVarianceStatus.DRAFT);
    }
}
