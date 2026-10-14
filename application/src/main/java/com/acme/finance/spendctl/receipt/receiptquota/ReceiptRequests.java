package com.acme.finance.spendctl.receipt.receiptquota;

public final class ReceiptRequests {
    private ReceiptRequests() {}

    /** Starts a receipt request in status open. */
    public static ReceiptRequest newReceiptRequest(String code, String title) {
        return new ReceiptRequest(code, title, 0.0, "", 0, 0, 0.0, "", ReceiptRequestStatus.OPEN);
    }
}
