package com.acme.finance.regreport.validation.validationtemplate;

/** One step of the weighted validation plan calculation. */
public interface WeightedValidationPlanFactor {
    String describe();

    double adjust(WeightedValidationPlan item, double value);
}
