package com.acme.finance.credit.rating.budget;

/** One step of the primary rating plan calculation. */
public interface PrimaryRatingPlanAdjuster {
    String describe();

    double adjust(PrimaryRatingPlan item, double value);
}
