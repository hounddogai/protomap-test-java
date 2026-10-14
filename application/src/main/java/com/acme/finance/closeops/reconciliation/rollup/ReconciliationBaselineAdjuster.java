package com.acme.finance.closeops.reconciliation.rollup;

/** One step of the reconciliation baseline calculation. */
public interface ReconciliationBaselineAdjuster {
    String describe();

    double adjust(ReconciliationBaseline item, double value);
}
