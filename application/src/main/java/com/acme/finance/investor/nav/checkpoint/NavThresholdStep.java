package com.acme.finance.investor.nav.checkpoint;

/** One step of the nav threshold calculation. */
public interface NavThresholdStep {
    String describe();

    double adjust(NavThreshold item, double value);
}
