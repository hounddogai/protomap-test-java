package com.acme.finance.investor.fund.proposal;

/** One step of the global fund slot calculation. */
public interface GlobalFundSlotFactor {
    String describe();

    double adjust(GlobalFundSlot item, double value);
}
