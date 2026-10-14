package com.acme.finance.investor.nav.checkpoint;

/** One step of the nav checkpoint calculation. */
public interface NavCheckpointStep {
    String describe();

    double adjust(NavCheckpoint item, double value);
}
