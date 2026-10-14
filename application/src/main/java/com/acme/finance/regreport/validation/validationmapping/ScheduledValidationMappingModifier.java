package com.acme.finance.regreport.validation.validationmapping;

/** One step of the scheduled validation mapping calculation. */
public interface ScheduledValidationMappingModifier {
    String describe();

    double adjust(ScheduledValidationMapping item, double value);
}
