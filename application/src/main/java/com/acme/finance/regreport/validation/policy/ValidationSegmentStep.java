package com.acme.finance.regreport.validation.policy;

/** One step of the validation segment calculation. */
public interface ValidationSegmentStep {
    String describe();

    double adjust(ValidationSegment item, double value);
}
