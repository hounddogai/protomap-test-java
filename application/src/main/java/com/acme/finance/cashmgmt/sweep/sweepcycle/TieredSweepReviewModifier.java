package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** One step of the tiered sweep review calculation. */
public interface TieredSweepReviewModifier {
    String describe();

    double adjust(TieredSweepReview item, double value);
}
