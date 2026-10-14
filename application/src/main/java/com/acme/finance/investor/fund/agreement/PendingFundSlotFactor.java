package com.acme.finance.investor.fund.agreement;

/** One step of the pending fund slot calculation. */
public interface PendingFundSlotFactor {
    String describe();

    double adjust(PendingFundSlot item, double value);
}
