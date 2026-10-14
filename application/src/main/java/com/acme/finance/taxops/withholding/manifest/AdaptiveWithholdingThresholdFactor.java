package com.acme.finance.taxops.withholding.manifest;

/** One step of the adaptive withholding threshold calculation. */
public interface AdaptiveWithholdingThresholdFactor {
    String describe();

    double adjust(AdaptiveWithholdingThreshold item, double value);
}
