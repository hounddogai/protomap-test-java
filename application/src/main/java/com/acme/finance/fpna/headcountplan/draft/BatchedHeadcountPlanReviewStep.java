package com.acme.finance.fpna.headcountplan.draft;

/** One step of the batched headcount plan review calculation. */
public interface BatchedHeadcountPlanReviewStep {
    String describe();

    double adjust(BatchedHeadcountPlanReview item, double value);
}
