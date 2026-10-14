package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** One step of the reconciliation batch calculation. */
public interface ReconciliationBatchAdjuster {
    String describe();

    double adjust(ReconciliationBatch item, double value);
}
