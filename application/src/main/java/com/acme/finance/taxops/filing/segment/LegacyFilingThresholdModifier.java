package com.acme.finance.taxops.filing.segment;

/** One step of the legacy filing threshold calculation. */
public interface LegacyFilingThresholdModifier {
    String describe();

    double adjust(LegacyFilingThreshold item, double value);
}
