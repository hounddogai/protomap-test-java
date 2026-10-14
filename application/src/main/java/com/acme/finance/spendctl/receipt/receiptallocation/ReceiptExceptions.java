package com.acme.finance.spendctl.receipt.receiptallocation;

public final class ReceiptExceptions {
    private ReceiptExceptions() {}

    /** Starts a receipt exception in status created. */
    public static ReceiptException newReceiptException(String code, String label) {
        return new ReceiptException(code, label, 0.0, "", 0, 0, "", 0.0, 0.0, 0, ReceiptExceptionStatus.CREATED);
    }
}
