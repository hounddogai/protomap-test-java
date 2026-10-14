package com.acme.finance.leasing.lease.agreement;

/** One step of the lease draft calculation. */
public interface LeaseDraftModifier {
    String describe();

    double adjust(LeaseDraft item, double value);
}
