package com.acme.finance.leasing.lease.slot;

/** One step of the lease tier calculation. */
public interface LeaseTierModifier {
    String describe();

    double adjust(LeaseTier item, double value);
}
