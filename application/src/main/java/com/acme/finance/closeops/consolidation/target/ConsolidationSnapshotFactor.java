package com.acme.finance.closeops.consolidation.target;

/** One step of the consolidation snapshot calculation. */
public interface ConsolidationSnapshotFactor {
    String describe();

    double adjust(ConsolidationSnapshot item, double value);
}
