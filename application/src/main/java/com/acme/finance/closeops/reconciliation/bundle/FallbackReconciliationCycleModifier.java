package com.acme.finance.closeops.reconciliation.bundle;

/** One step of the fallback reconciliation cycle calculation. */
public interface FallbackReconciliationCycleModifier {
    String describe();

    double adjust(FallbackReconciliationCycle item, double value);
}
