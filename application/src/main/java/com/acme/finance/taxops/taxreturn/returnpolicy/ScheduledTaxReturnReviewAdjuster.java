package com.acme.finance.taxops.taxreturn.returnpolicy;

/** One step of the scheduled tax return review calculation. */
public interface ScheduledTaxReturnReviewAdjuster {
    String describe();

    double adjust(ScheduledTaxReturnReview item, double value);
}
