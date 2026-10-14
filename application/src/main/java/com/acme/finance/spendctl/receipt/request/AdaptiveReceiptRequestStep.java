package com.acme.finance.spendctl.receipt.request;

/** One step of the adaptive receipt request calculation. */
public interface AdaptiveReceiptRequestStep {
    String describe();

    double adjust(AdaptiveReceiptRequest item, double value);
}
