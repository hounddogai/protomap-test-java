package com.acme.finance.regreport.validation.mapping;

/** One step of the validation estimate calculation. */
public interface ValidationEstimateAdjuster {
    String describe();

    double adjust(ValidationEstimate item, double value);
}
