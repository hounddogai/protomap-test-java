package com.acme.finance.spendctl.receipt.batch;

/** One step of the lenient receipt variance calculation. */
public interface LenientReceiptVarianceAdjuster {
    String describe();

    double adjust(LenientReceiptVariance item, double value);
}
