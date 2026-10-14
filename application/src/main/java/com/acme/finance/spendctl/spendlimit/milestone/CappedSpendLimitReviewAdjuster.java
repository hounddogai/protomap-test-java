package com.acme.finance.spendctl.spendlimit.milestone;

/** One step of the capped spend limit review calculation. */
public interface CappedSpendLimitReviewAdjuster {
    String describe();

    double adjust(CappedSpendLimitReview item, double value);
}
