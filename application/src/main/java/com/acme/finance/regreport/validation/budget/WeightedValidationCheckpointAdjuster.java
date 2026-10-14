package com.acme.finance.regreport.validation.budget;

/** One step of the weighted validation checkpoint calculation. */
public interface WeightedValidationCheckpointAdjuster {
    String describe();

    double adjust(WeightedValidationCheckpoint item, double value);
}
