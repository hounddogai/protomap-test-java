package com.acme.finance.spendctl.receipt.agreement;

/** One step of the receipt checkpoint calculation. */
public interface ReceiptCheckpointStep {
    String describe();

    double adjust(ReceiptCheckpoint item, double value);
}
