package com.acme.finance.closeops.reconciliation.rollup;

/** One step of the reconciliation rollup calculation. */
public interface ReconciliationRollupStep {
    String describe();

    double adjust(ReconciliationRollup item, double value);
}
