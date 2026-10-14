package com.acme.finance.investor.commitment.target;

/** One step of the scheduled commitment threshold calculation. */
public interface ScheduledCommitmentThresholdFactor {
    String describe();

    double adjust(ScheduledCommitmentThreshold item, double value);
}
