package com.acme.finance.spendctl.receipt.allocation;

/** One step of the receipt score calculation. */
public interface ReceiptScoreAdjuster {
    String describe();

    double adjust(ReceiptScore item, double value);
}
