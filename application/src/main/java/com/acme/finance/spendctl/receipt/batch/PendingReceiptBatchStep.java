package com.acme.finance.spendctl.receipt.batch;

/** One step of the pending receipt batch calculation. */
public interface PendingReceiptBatchStep {
    String describe();

    double adjust(PendingReceiptBatch item, double value);
}
