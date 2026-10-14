package com.acme.finance.spendctl.receipt.bundle;

/** One step of the receipt metric calculation. */
public interface ReceiptMetricModifier {
    String describe();

    double adjust(ReceiptMetric item, double value);
}
