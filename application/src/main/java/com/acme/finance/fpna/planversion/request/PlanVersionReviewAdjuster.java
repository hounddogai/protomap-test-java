package com.acme.finance.fpna.planversion.request;

/** One step of the plan version review calculation. */
public interface PlanVersionReviewAdjuster {
    String describe();

    double adjust(PlanVersionReview item, double value);
}
