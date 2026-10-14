package com.acme.finance.spendctl.receipt.receiptallocation;

public final class StrictReceiptExceptions {
    private StrictReceiptExceptions() {}

    /** Starts a strict receipt exception in status draft. */
    public static StrictReceiptException newStrictReceiptException(String code, String name) {
        return new StrictReceiptException(code, name, 0.0, "", 0, StrictReceiptExceptionStatus.DRAFT);
    }
}
