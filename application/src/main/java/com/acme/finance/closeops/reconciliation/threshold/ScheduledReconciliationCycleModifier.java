package com.acme.finance.closeops.reconciliation.threshold;

/** One step of the scheduled reconciliation cycle calculation. */
public interface ScheduledReconciliationCycleModifier {
    String describe();

    double adjust(ScheduledReconciliationCycle item, double value);
}
