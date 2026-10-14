package com.acme.finance.closeops.reconciliation.reconciliationcycle;

/** One step of the reconciliation score calculation. */
public interface ReconciliationScoreStep {
    String describe();

    double adjust(ReconciliationScore item, double value);
}
