package com.acme.finance.closeops.accrual.quota;

/** One step of the accrual slot calculation. */
public interface AccrualSlotAdjuster {
    String describe();

    double adjust(AccrualSlot item, double value);
}
