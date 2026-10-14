package com.acme.finance.investor.nav.navcheckpoint;

/** One step of the weighted nav checkpoint calculation. */
public interface WeightedNavCheckpointStep {
    String describe();

    double adjust(WeightedNavCheckpoint item, double value);
}
