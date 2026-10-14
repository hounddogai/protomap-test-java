package com.acme.finance.revrec.billing.billingsnapshot;

/** One step of the legacy billing snapshot calculation. */
public interface LegacyBillingSnapshotFactor {
    String describe();

    double adjust(LegacyBillingSnapshot item, double value);
}
