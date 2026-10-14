package com.acme.finance.closeops.reconciliation.budget;

/** One step of the reconciliation summary calculation. */
public interface ReconciliationSummaryModifier {
    String describe();

    double adjust(ReconciliationSummary item, double value);
}
