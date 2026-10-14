package com.acme.finance.revrec.deferral.checkpoint;

/** One step of the adaptive deferral checkpoint calculation. */
public interface AdaptiveDeferralCheckpointAdjuster {
    String describe();

    double adjust(AdaptiveDeferralCheckpoint item, double value);
}
