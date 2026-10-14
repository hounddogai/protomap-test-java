package com.acme.finance.spendctl.receipt.review;

/** One step of the primary receipt review calculation. */
public interface PrimaryReceiptReviewFactor {
    String describe();

    double adjust(PrimaryReceiptReview item, double value);
}
