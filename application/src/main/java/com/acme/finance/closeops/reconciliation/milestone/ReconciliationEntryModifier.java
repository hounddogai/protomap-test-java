package com.acme.finance.closeops.reconciliation.milestone;

/** One step of the reconciliation entry calculation. */
public interface ReconciliationEntryModifier {
    String describe();

    double adjust(ReconciliationEntry item, double value);
}
