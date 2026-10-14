package com.acme.finance.regreport.validation.mapping;

/** One step of the regional validation segment calculation. */
public interface RegionalValidationSegmentModifier {
    String describe();

    double adjust(RegionalValidationSegment item, double value);
}
