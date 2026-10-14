package com.acme.finance.credit.rating.batch;

/** One step of the rating preference calculation. */
public interface RatingPreferenceStep {
    String describe();

    double adjust(RatingPreference item, double value);
}
