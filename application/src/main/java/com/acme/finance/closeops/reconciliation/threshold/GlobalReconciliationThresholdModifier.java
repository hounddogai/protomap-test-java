package com.acme.finance.closeops.reconciliation.threshold;

/** One step of the global reconciliation threshold calculation. */
public interface GlobalReconciliationThresholdModifier {
    String describe();

    double adjust(GlobalReconciliationThreshold item, double value);
}
