package com.acme.finance.regreport.validation.mapping;

/** One step of the validation mapping calculation. */
public interface ValidationMappingAdjuster {
    String describe();

    double adjust(ValidationMapping item, double value);
}
