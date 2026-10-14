package com.acme.finance.taxops.provision.checkpoint;

/** One step of the adaptive provision checkpoint calculation. */
public interface AdaptiveProvisionCheckpointAdjuster {
    String describe();

    double adjust(AdaptiveProvisionCheckpoint item, double value);
}
