package com.acme.finance.regreport.statutoryreturn.returngroup;

/** One step of the tiered statutory return snapshot calculation. */
public interface TieredStatutoryReturnSnapshotStep {
    String describe();

    double adjust(TieredStatutoryReturnSnapshot item, double value);
}
