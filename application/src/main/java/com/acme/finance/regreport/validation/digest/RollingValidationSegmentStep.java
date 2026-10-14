package com.acme.finance.regreport.validation.digest;

/** One step of the rolling validation segment calculation. */
public interface RollingValidationSegmentStep {
    String describe();

    double adjust(RollingValidationSegment item, double value);
}
