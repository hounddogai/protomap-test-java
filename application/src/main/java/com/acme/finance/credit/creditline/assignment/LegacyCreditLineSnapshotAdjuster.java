package com.acme.finance.credit.creditline.assignment;

/** One step of the legacy credit line snapshot calculation. */
public interface LegacyCreditLineSnapshotAdjuster {
    String describe();

    double adjust(LegacyCreditLineSnapshot item, double value);
}
