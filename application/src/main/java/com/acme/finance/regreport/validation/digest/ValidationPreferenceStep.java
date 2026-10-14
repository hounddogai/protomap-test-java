package com.acme.finance.regreport.validation.digest;

/** One step of the validation preference calculation. */
public interface ValidationPreferenceStep {
    String describe();

    double adjust(ValidationPreference item, double value);
}
