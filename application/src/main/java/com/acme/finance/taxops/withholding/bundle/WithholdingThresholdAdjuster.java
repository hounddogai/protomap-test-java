package com.acme.finance.taxops.withholding.bundle;

/** One step of the withholding threshold calculation. */
public interface WithholdingThresholdAdjuster {
    String describe();

    double adjust(WithholdingThreshold item, double value);
}
