package com.acme.finance.taxops.taxreturn.group;

/** One step of the tax return slot calculation. */
public interface TaxReturnSlotStep {
    String describe();

    double adjust(TaxReturnSlot item, double value);
}
