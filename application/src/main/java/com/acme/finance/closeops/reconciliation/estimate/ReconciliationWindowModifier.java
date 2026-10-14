package com.acme.finance.closeops.reconciliation.estimate;

/** One step of the reconciliation window calculation. */
public interface ReconciliationWindowModifier {
    String describe();

    double adjust(ReconciliationWindow item, double value);
}
