package com.acme.finance.taxops.withholding.baseline;

/** One step of the withholding mapping calculation. */
public interface WithholdingMappingStep {
    String describe();

    double adjust(WithholdingMapping item, double value);
}
