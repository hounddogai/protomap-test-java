package com.acme.finance.revrec.deferral.window;

/** One step of the pending deferral checkpoint calculation. */
public interface PendingDeferralCheckpointAdjuster {
    String describe();

    double adjust(PendingDeferralCheckpoint item, double value);
}
