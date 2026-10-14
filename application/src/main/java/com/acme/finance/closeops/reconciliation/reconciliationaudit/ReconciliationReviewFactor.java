package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** One step of the reconciliation review calculation. */
public interface ReconciliationReviewFactor {
    String describe();

    double adjust(ReconciliationReview item, double value);
}
