package com.acme.finance.credit.rating.cycle;

/** One step of the adaptive rating cycle calculation. */
public interface AdaptiveRatingCycleAdjuster {
    String describe();

    double adjust(AdaptiveRatingCycle item, double value);
}
