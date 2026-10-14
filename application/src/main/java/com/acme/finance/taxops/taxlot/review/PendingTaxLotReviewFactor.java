package com.acme.finance.taxops.taxlot.review;

/** One step of the pending tax lot review calculation. */
public interface PendingTaxLotReviewFactor {
    String describe();

    double adjust(PendingTaxLotReview item, double value);
}
