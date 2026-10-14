package com.acme.finance.regreport.validation.target;

/** One step of the validation target calculation. */
public interface ValidationTargetModifier {
    String describe();

    double adjust(ValidationTarget item, double value);
}
