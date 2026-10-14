package com.acme.finance.credit.rating.ratingwindow;

/** One step of the adaptive rating record calculation. */
public interface AdaptiveRatingRecordStep {
    String describe();

    double adjust(AdaptiveRatingRecord item, double value);
}
