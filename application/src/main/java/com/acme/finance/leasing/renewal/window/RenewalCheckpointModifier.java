package com.acme.finance.leasing.renewal.window;

/** One step of the renewal checkpoint calculation. */
public interface RenewalCheckpointModifier {
    String describe();

    double adjust(RenewalCheckpoint item, double value);
}
