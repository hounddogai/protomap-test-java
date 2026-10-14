package com.acme.finance.spendctl.receipt.receiptagreement;

/** One step of the receipt estimate calculation. */
public interface ReceiptEstimateAdjuster {
    String describe();

    double adjust(ReceiptEstimate item, double value);
}
