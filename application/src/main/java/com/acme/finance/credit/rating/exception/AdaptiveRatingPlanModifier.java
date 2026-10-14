package com.acme.finance.credit.rating.exception;

/** One step of the adaptive rating plan calculation. */
public interface AdaptiveRatingPlanModifier {
    String describe();

    double adjust(AdaptiveRatingPlan item, double value);
}
