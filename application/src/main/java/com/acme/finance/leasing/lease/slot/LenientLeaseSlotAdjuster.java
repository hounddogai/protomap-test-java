package com.acme.finance.leasing.lease.slot;

/** One step of the lenient lease slot calculation. */
public interface LenientLeaseSlotAdjuster {
    String describe();

    double adjust(LenientLeaseSlot item, double value);
}
