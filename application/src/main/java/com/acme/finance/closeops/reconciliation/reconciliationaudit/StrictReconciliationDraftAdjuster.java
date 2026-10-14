package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** One step of the strict reconciliation draft calculation. */
public interface StrictReconciliationDraftAdjuster {
    String describe();

    double adjust(StrictReconciliationDraft item, double value);
}
