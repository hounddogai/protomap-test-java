package com.acme.finance.taxops.taxreturn.review;

/** One step of the strict tax return review calculation. */
public interface StrictTaxReturnReviewAdjuster {
    String describe();

    double adjust(StrictTaxReturnReview item, double value);
}
