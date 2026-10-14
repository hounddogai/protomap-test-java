package com.acme.finance.spendctl.receipt.baseline;

public final class ReceiptBatches {
    private ReceiptBatches() {}

    /** Starts a receipt batch in status requested. */
    public static ReceiptBatch newReceiptBatch(String code, String title) {
        return new ReceiptBatch(code, title, "", "", 0.0, 0, "", 0.0, false, ReceiptBatchStatus.REQUESTED);
    }
}
