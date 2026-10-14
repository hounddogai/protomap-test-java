package com.acme.finance.credit.limitbreach.review;

/** One step of the limit breach review calculation. */
public interface LimitBreachReviewStep {
    String describe();

    double adjust(LimitBreachReview item, double value);
}
