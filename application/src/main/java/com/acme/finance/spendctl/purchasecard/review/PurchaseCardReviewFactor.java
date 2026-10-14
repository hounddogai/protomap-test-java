package com.acme.finance.spendctl.purchasecard.review;

/** One step of the purchase card review calculation. */
public interface PurchaseCardReviewFactor {
    String describe();

    double adjust(PurchaseCardReview item, double value);
}
