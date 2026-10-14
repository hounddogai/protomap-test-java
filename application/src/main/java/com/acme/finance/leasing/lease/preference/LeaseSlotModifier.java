package com.acme.finance.leasing.lease.preference;

/** One step of the lease slot calculation. */
public interface LeaseSlotModifier {
    String describe();

    double adjust(LeaseSlot item, double value);
}
