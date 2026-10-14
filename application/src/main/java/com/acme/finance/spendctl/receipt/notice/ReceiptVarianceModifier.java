package com.acme.finance.spendctl.receipt.notice;

/** One step of the receipt variance calculation. */
public interface ReceiptVarianceModifier {
    String describe();

    double adjust(ReceiptVariance item, double value);
}
