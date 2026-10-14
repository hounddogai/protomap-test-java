package com.acme.finance.credit.rating.threshold;

/** One step of the rating threshold calculation. */
public interface RatingThresholdStep {
    String describe();

    double adjust(RatingThreshold item, double value);
}
