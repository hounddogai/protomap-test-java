package com.acme.finance.closeops.reconciliation.rule;

/** One step of the reconciliation draft calculation. */
public interface ReconciliationDraftFactor {
    String describe();

    double adjust(ReconciliationDraft item, double value);
}
