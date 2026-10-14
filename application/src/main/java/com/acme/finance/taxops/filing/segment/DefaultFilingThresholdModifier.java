package com.acme.finance.taxops.filing.segment;

/** One step of the default filing threshold calculation. */
public interface DefaultFilingThresholdModifier {
    String describe();

    double adjust(DefaultFilingThreshold item, double value);
}
