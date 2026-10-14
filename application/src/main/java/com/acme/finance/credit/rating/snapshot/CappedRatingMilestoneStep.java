package com.acme.finance.credit.rating.snapshot;

/** One step of the capped rating milestone calculation. */
public interface CappedRatingMilestoneStep {
    String describe();

    double adjust(CappedRatingMilestone item, double value);
}
