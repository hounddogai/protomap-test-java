package com.acme.finance.cashmgmt.sweep.review;

/** One step of the sweep review calculation. */
public interface SweepReviewFactor {
    String describe();

    double adjust(SweepReview item, double value);
}
