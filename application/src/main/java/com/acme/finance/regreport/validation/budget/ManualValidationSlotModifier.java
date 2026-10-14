package com.acme.finance.regreport.validation.budget;

/** One step of the manual validation slot calculation. */
public interface ManualValidationSlotModifier {
    String describe();

    double adjust(ManualValidationSlot item, double value);
}
