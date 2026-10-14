package com.acme.finance.regreport.validation.proposal;

/** One step of the validation entry calculation. */
public interface ValidationEntryFactor {
    String describe();

    double adjust(ValidationEntry item, double value);
}
