package com.acme.finance.credit.rating.batch;

/** One step of the rating profile calculation. */
public interface RatingProfileAdjuster {
    String describe();

    double adjust(RatingProfile item, double value);
}
