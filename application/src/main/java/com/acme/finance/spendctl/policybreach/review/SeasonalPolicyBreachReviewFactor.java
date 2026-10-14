package com.acme.finance.spendctl.policybreach.review;

/** One step of the seasonal policy breach review calculation. */
public interface SeasonalPolicyBreachReviewFactor {
    String describe();

    double adjust(SeasonalPolicyBreachReview item, double value);
}
