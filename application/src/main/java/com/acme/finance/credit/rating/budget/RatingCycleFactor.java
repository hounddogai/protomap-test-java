package com.acme.finance.credit.rating.budget;

/** One step of the rating cycle calculation. */
public interface RatingCycleFactor {
    String describe();

    double adjust(RatingCycle item, double value);
}
