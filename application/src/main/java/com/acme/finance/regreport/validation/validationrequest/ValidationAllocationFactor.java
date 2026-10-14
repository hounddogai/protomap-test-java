package com.acme.finance.regreport.validation.validationrequest;

/** One step of the validation allocation calculation. */
public interface ValidationAllocationFactor {
    String describe();

    double adjust(ValidationAllocation item, double value);
}
