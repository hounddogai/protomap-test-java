package com.acme.finance.closeops.reconciliation.bundle;

/** One step of the default reconciliation digest calculation. */
public interface DefaultReconciliationDigestFactor {
    String describe();

    double adjust(DefaultReconciliationDigest item, double value);
}
