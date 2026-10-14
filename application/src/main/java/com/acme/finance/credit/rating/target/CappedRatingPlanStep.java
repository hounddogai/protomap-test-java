package com.acme.finance.credit.rating.target;

/** One step of the capped rating plan calculation. */
public interface CappedRatingPlanStep {
    String describe();

    double adjust(CappedRatingPlan item, double value);
}
