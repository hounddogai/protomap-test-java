package com.acme.finance.revrec.standaloneprice.adjustment;

/** One step of the rolling standalone price review calculation. */
public interface RollingStandalonePriceReviewFactor {
    String describe();

    double adjust(RollingStandalonePriceReview item, double value);
}
