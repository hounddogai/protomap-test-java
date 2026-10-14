package com.acme.finance.regreport.validation.validationtemplate;

/** One step of the weighted validation metric calculation. */
public interface WeightedValidationMetricStep {
    String describe();

    double adjust(WeightedValidationMetric item, double value);
}
