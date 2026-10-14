package com.acme.finance.taxops.withholding.withholdingrule;

/** One step of the lenient withholding slot calculation. */
public interface LenientWithholdingSlotModifier {
    String describe();

    double adjust(LenientWithholdingSlot item, double value);
}
