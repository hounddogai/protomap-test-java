package com.acme.finance.revrec.standaloneprice.window;

/** One step of the standalone price review calculation. */
public interface StandalonePriceReviewFactor {
    String describe();

    double adjust(StandalonePriceReview item, double value);
}
