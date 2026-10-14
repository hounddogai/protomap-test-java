package com.acme.finance.taxops.withholding.baseline;

/** One step of the withholding target calculation. */
public interface WithholdingTargetAdjuster {
    String describe();

    double adjust(WithholdingTarget item, double value);
}
