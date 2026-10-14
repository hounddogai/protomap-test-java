package com.acme.finance.revrec.deferral.review;

/** One step of the deferral review calculation. */
public interface DeferralReviewAdjuster {
    String describe();

    double adjust(DeferralReview item, double value);
}
