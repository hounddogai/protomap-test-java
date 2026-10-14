package com.acme.finance.revrec.deferral.summary;

/** One step of the deferral checkpoint calculation. */
public interface DeferralCheckpointStep {
    String describe();

    double adjust(DeferralCheckpoint item, double value);
}
