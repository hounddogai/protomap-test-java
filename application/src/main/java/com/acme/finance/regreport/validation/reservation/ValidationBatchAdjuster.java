package com.acme.finance.regreport.validation.reservation;

/** One step of the validation batch calculation. */
public interface ValidationBatchAdjuster {
    String describe();

    double adjust(ValidationBatch item, double value);
}
