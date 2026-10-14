package com.acme.finance.investor.allocation.snapshot;

/** One step of the legacy allocation snapshot calculation. */
public interface LegacyAllocationSnapshotModifier {
    String describe();

    double adjust(LegacyAllocationSnapshot item, double value);
}
