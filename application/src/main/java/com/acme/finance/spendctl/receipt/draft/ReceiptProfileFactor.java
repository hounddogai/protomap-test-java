package com.acme.finance.spendctl.receipt.draft;

/** One step of the receipt profile calculation. */
public interface ReceiptProfileFactor {
    String describe();

    double adjust(ReceiptProfile item, double value);
}
