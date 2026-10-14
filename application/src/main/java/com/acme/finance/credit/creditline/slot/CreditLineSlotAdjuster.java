package com.acme.finance.credit.creditline.slot;

/** One step of the credit line slot calculation. */
public interface CreditLineSlotAdjuster {
    String describe();

    double adjust(CreditLineSlot item, double value);
}
