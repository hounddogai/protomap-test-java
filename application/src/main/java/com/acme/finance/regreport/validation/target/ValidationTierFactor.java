package com.acme.finance.regreport.validation.target;

/** One step of the validation tier calculation. */
public interface ValidationTierFactor {
    String describe();

    double adjust(ValidationTier item, double value);
}
