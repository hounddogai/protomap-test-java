package com.acme.finance.investor.distribution.review;

/** One step of the strict distribution review calculation. */
public interface StrictDistributionReviewStep {
    String describe();

    double adjust(StrictDistributionReview item, double value);
}
