package com.acme.finance.spendctl.receipt.receiptquota;

/** One step of the receipt request calculation. */
public interface ReceiptRequestFactor {
    String describe();

    double adjust(ReceiptRequest item, double value);
}
