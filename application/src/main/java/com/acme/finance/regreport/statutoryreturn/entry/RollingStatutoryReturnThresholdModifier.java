package com.acme.finance.regreport.statutoryreturn.entry;

/** One step of the rolling statutory return threshold calculation. */
public interface RollingStatutoryReturnThresholdModifier {
    String describe();

    double adjust(RollingStatutoryReturnThreshold item, double value);
}
