package com.acme.finance.closeops.periodclose.closeestimate;

/** One step of the weighted period close estimate calculation. */
public interface WeightedPeriodCloseEstimateStep {
    String describe();

    double adjust(WeightedPeriodCloseEstimate item, double value);
}
