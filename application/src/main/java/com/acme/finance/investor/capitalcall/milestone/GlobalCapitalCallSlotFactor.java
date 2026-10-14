package com.acme.finance.investor.capitalcall.milestone;

/** One step of the global capital call slot calculation. */
public interface GlobalCapitalCallSlotFactor {
    String describe();

    double adjust(GlobalCapitalCallSlot item, double value);
}
