package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** One step of the batched reconciliation cycle calculation. */
public interface BatchedReconciliationCycleAdjuster {
    String describe();

    double adjust(BatchedReconciliationCycle item, double value);
}
