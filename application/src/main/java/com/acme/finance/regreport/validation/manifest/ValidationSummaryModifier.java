package com.acme.finance.regreport.validation.manifest;

/** One step of the validation summary calculation. */
public interface ValidationSummaryModifier {
    String describe();

    double adjust(ValidationSummary item, double value);
}
