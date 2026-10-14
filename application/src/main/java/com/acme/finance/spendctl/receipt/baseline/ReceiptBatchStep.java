package com.acme.finance.spendctl.receipt.baseline;

/** One step of the receipt batch calculation. */
public interface ReceiptBatchStep {
    String describe();

    double adjust(ReceiptBatch item, double value);
}
