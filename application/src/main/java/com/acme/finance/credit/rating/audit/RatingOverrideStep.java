package com.acme.finance.credit.rating.audit;

/** One step of the rating override calculation. */
public interface RatingOverrideStep {
    String describe();

    double adjust(RatingOverride item, double value);
}
