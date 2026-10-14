package com.acme.finance.taxops.filing.filingentry;

/** One step of the filing slot calculation. */
public interface FilingSlotFactor {
    String describe();

    double adjust(FilingSlot item, double value);
}
