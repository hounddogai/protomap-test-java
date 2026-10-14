package com.acme.finance.closeops.reconciliation.adjustment;

/** One step of the lenient reconciliation preference calculation. */
public interface LenientReconciliationPreferenceAdjuster {
    String describe();

    double adjust(LenientReconciliationPreference item, double value);
}
