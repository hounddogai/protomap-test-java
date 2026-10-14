package com.acme.finance.spendctl.receipt.review;

/** One step of the receipt summary calculation. */
public interface ReceiptSummaryAdjuster {
    String describe();

    double adjust(ReceiptSummary item, double value);
}
