package com.acme.finance.investor.distribution.profile;

/** One step of the adaptive distribution checkpoint calculation. */
public interface AdaptiveDistributionCheckpointStep {
    String describe();

    double adjust(AdaptiveDistributionCheckpoint item, double value);
}
