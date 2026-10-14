package com.acme.finance.taxops.withholding.slot;

/** One step of the rolling withholding threshold calculation. */
public interface RollingWithholdingThresholdAdjuster {
    String describe();

    double adjust(RollingWithholdingThreshold item, double value);
}
