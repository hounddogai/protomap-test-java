package com.acme.finance.closeops.elimination.threshold;

/** One step of the scheduled elimination estimate calculation. */
public interface ScheduledEliminationEstimateAdjuster {
    String describe();

    double adjust(ScheduledEliminationEstimate item, double value);
}
