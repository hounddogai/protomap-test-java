package com.acme.finance.credit.creditline.quota;

/** One step of the pending credit line slot calculation. */
public interface PendingCreditLineSlotAdjuster {
    String describe();

    double adjust(PendingCreditLineSlot item, double value);
}
