package com.acme.finance.investor.commitment.threshold;

/** One step of the scheduled commitment metric calculation. */
public interface ScheduledCommitmentMetricAdjuster {
    String describe();

    double adjust(ScheduledCommitmentMetric item, double value);
}
