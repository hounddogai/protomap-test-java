package com.acme.finance.spendctl.policybreach.forecast;

/** One step of the policy breach review calculation. */
public interface PolicyBreachReviewStep {
    String describe();

    double adjust(PolicyBreachReview item, double value);
}
