package com.acme.finance.credit.rating.target;

/** One step of the rating target calculation. */
public interface RatingTargetStep {
    String describe();

    double adjust(RatingTarget item, double value);
}
