package com.acme.finance.spendctl.spendlimit.preference;

/** One step of the spend limit review calculation. */
public interface SpendLimitReviewStep {
    String describe();

    double adjust(SpendLimitReview item, double value);
}
