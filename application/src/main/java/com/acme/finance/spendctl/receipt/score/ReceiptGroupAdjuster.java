package com.acme.finance.spendctl.receipt.score;

/** One step of the receipt group calculation. */
public interface ReceiptGroupAdjuster {
    String describe();

    double adjust(ReceiptGroup item, double value);
}
