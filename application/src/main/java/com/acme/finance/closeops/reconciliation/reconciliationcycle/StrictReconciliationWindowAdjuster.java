package com.acme.finance.closeops.reconciliation.reconciliationcycle;

/** One step of the strict reconciliation window calculation. */
public interface StrictReconciliationWindowAdjuster {
    String describe();

    double adjust(StrictReconciliationWindow item, double value);
}
