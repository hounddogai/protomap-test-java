package com.acme.finance.spendctl.receipt.review;

public final class ReceiptSummaries {
    private ReceiptSummaries() {}

    /** Starts a receipt summary in status idle. */
    public static ReceiptSummary newReceiptSummary(String code, String name) {
        return new ReceiptSummary(code, name, "", 0, "", "", false, 0, ReceiptSummaryStatus.IDLE);
    }
}
