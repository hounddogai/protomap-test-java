package com.acme.finance.credit.rating.window;

/** One step of the rating plan calculation. */
public interface RatingPlanAdjuster {
    String describe();

    double adjust(RatingPlan item, double value);
}
