package com.acme.finance.closeops.reconciliation.reconciliationcycle;

/** One step of the global reconciliation cycle calculation. */
public interface GlobalReconciliationCycleModifier {
    String describe();

    double adjust(GlobalReconciliationCycle item, double value);
}
