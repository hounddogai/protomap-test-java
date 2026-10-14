package com.acme.finance.credit.rating.cycle;

/** One step of the adaptive rating mapping calculation. */
public interface AdaptiveRatingMappingStep {
    String describe();

    double adjust(AdaptiveRatingMapping item, double value);
}
