package com.acme.finance.taxops.withholding.template;

/** One step of the fallback withholding slot calculation. */
public interface FallbackWithholdingSlotFactor {
    String describe();

    double adjust(FallbackWithholdingSlot item, double value);
}
