package com.acme.finance.closeops.reconciliation.group;

/** One step of the reconciliation manifest calculation. */
public interface ReconciliationManifestAdjuster {
    String describe();

    double adjust(ReconciliationManifest item, double value);
}
