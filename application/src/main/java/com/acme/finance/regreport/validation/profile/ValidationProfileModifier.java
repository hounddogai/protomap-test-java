package com.acme.finance.regreport.validation.profile;

/** One step of the validation profile calculation. */
public interface ValidationProfileModifier {
    String describe();

    double adjust(ValidationProfile item, double value);
}
