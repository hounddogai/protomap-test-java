package com.acme.finance.regreport.validation.claim;

/** One step of the validation notice calculation. */
public interface ValidationNoticeFactor {
    String describe();

    double adjust(ValidationNotice item, double value);
}
