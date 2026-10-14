package com.acme.finance.closeops.reconciliation.rule;

/** One step of the reconciliation group calculation. */
public interface ReconciliationGroupAdjuster {
    String describe();

    double adjust(ReconciliationGroup item, double value);
}
