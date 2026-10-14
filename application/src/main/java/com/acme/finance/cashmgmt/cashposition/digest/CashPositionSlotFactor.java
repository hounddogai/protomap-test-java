package com.acme.finance.cashmgmt.cashposition.digest;

/** One step of the cash position slot calculation. */
public interface CashPositionSlotFactor {
    String describe();

    double adjust(CashPositionSlot item, double value);
}
