package com.acme.finance.regreport.validation.quota;

/** One step of the validation bundle calculation. */
public interface ValidationBundleModifier {
    String describe();

    double adjust(ValidationBundle item, double value);
}
