package com.acme.finance.closeops.reconciliation.estimate;

/** One step of the reconciliation estimate calculation. */
public interface ReconciliationEstimateStep {
    String describe();

    double adjust(ReconciliationEstimate item, double value);
}
