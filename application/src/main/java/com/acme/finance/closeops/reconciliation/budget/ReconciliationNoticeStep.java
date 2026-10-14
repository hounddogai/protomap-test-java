package com.acme.finance.closeops.reconciliation.budget;

/** One step of the reconciliation notice calculation. */
public interface ReconciliationNoticeStep {
    String describe();

    double adjust(ReconciliationNotice item, double value);
}
