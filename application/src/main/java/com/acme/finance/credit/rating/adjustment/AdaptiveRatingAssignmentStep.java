package com.acme.finance.credit.rating.adjustment;

/** One step of the adaptive rating assignment calculation. */
public interface AdaptiveRatingAssignmentStep {
    String describe();

    double adjust(AdaptiveRatingAssignment item, double value);
}
