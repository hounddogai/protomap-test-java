package com.acme.finance.closeops.reconciliation.cycle;

/** One step of the lenient reconciliation summary calculation. */
public interface LenientReconciliationSummaryFactor {
    String describe();

    double adjust(LenientReconciliationSummary item, double value);
}
