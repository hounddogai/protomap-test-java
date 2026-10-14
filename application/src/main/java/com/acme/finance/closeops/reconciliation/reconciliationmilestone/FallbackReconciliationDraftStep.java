package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** One step of the fallback reconciliation draft calculation. */
public interface FallbackReconciliationDraftStep {
    String describe();

    double adjust(FallbackReconciliationDraft item, double value);
}
