package com.acme.finance.taxops.withholding.slot;

/** One step of the withholding slot calculation. */
public interface WithholdingSlotStep {
    String describe();

    double adjust(WithholdingSlot item, double value);
}
