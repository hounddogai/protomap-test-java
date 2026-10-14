package com.acme.finance.regreport.statutoryreturn.threshold;

/** One step of the statutory return threshold calculation. */
public interface StatutoryReturnThresholdAdjuster {
    String describe();

    double adjust(StatutoryReturnThreshold item, double value);
}
