package com.acme.finance.leasing.renewal.review;

/** One step of the renewal review calculation. */
public interface RenewalReviewModifier {
    String describe();

    double adjust(RenewalReview item, double value);
}
