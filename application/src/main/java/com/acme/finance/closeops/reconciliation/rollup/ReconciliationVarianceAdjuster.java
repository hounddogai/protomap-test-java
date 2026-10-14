package com.acme.finance.closeops.reconciliation.rollup;

/** One step of the reconciliation variance calculation. */
public interface ReconciliationVarianceAdjuster {
    String describe();

    double adjust(ReconciliationVariance item, double value);
}
