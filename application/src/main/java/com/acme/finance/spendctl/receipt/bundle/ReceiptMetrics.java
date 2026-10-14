package com.acme.finance.spendctl.receipt.bundle;

public final class ReceiptMetrics {
    private ReceiptMetrics() {}

    /** Starts a receipt metric in status open. */
    public static ReceiptMetric newReceiptMetric(String code, String label) {
        return new ReceiptMetric(code, label, 0, false, 0.0, "", "", ReceiptMetricStatus.OPEN);
    }
}
