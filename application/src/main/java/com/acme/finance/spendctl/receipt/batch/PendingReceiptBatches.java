package com.acme.finance.spendctl.receipt.batch;

public final class PendingReceiptBatches {
    private PendingReceiptBatches() {}

    /** Starts a pending receipt batch in status planned. */
    public static PendingReceiptBatch newPendingReceiptBatch(String code, String name) {
        return new PendingReceiptBatch(code, name, 0, 0, 0.0, false, PendingReceiptBatchStatus.PLANNED);
    }
}
