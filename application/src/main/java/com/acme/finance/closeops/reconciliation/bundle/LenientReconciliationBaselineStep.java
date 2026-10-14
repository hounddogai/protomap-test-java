package com.acme.finance.closeops.reconciliation.bundle;

/** One step of the lenient reconciliation baseline calculation. */
public interface LenientReconciliationBaselineStep {
    String describe();

    double adjust(LenientReconciliationBaseline item, double value);
}
