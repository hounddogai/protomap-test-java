package com.acme.finance.spendctl.spendlimit.limitrule;

/** One step of the rolling spend limit review calculation. */
public interface RollingSpendLimitReviewAdjuster {
    String describe();

    double adjust(RollingSpendLimitReview item, double value);
}
