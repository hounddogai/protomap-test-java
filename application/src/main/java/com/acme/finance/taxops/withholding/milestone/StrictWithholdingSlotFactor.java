package com.acme.finance.taxops.withholding.milestone;

/** One step of the strict withholding slot calculation. */
public interface StrictWithholdingSlotFactor {
    String describe();

    double adjust(StrictWithholdingSlot item, double value);
}
