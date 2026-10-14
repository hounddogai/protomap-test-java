package com.acme.finance.taxops.taxlot.exception;

/** One step of the tax lot review calculation. */
public interface TaxLotReviewFactor {
    String describe();

    double adjust(TaxLotReview item, double value);
}
