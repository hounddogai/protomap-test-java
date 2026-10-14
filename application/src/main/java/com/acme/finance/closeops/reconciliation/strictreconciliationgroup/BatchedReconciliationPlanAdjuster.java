package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** One step of the batched reconciliation plan calculation. */
public interface BatchedReconciliationPlanAdjuster {
    String describe();

    double adjust(BatchedReconciliationPlan item, double value);
}
