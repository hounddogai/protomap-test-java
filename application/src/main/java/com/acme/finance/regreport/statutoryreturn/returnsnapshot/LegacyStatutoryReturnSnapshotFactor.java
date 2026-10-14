package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

/** One step of the legacy statutory return snapshot calculation. */
public interface LegacyStatutoryReturnSnapshotFactor {
    String describe();

    double adjust(LegacyStatutoryReturnSnapshot item, double value);
}
