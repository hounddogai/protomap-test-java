package com.acme.finance.spendctl.receipt.preference;

/** One step of the receipt review calculation. */
public interface ReceiptReviewModifier {
    String describe();

    double adjust(ReceiptReview item, double value);
}
