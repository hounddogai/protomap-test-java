package com.acme.finance.taxops.taxreturn.assignment;

/** One step of the legacy tax return review calculation. */
public interface LegacyTaxReturnReviewFactor {
    String describe();

    double adjust(LegacyTaxReturnReview item, double value);
}
