package com.acme.finance.regreport.validation.policy;

/** One step of the tiered validation segment calculation. */
public interface TieredValidationSegmentStep {
    String describe();

    double adjust(TieredValidationSegment item, double value);
}
