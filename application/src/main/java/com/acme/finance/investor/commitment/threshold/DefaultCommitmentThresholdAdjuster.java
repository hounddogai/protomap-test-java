package com.acme.finance.investor.commitment.threshold;

/** One step of the default commitment threshold calculation. */
public interface DefaultCommitmentThresholdAdjuster {
    String describe();

    double adjust(DefaultCommitmentThreshold item, double value);
}
