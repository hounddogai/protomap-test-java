package com.acme.finance.spendctl.purchasecard.review;

/** One step of the seasonal purchase card review calculation. */
public interface SeasonalPurchaseCardReviewFactor {
    String describe();

    double adjust(SeasonalPurchaseCardReview item, double value);
}
