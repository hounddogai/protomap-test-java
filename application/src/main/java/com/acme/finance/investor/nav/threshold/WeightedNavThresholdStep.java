package com.acme.finance.investor.nav.threshold;

/** One step of the weighted nav threshold calculation. */
public interface WeightedNavThresholdStep {
    String describe();

    double adjust(WeightedNavThreshold item, double value);
}
