package com.acme.finance.regreport.validation.milestone;

/** One step of the validation slot calculation. */
public interface ValidationSlotFactor {
    String describe();

    double adjust(ValidationSlot item, double value);
}
