package com.acme.finance.revrec.billing.score;

/** One step of the billing review calculation. */
public interface BillingReviewAdjuster {
    String describe();

    double adjust(BillingReview item, double value);
}
