package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public final class ReconciliationReviews {
    private ReconciliationReviews() {}

    /** Starts a reconciliation review in status new. */
    public static ReconciliationReview newReconciliationReview(String code, String title) {
        return new ReconciliationReview(code, title, 0.0, "", "", ReconciliationReviewStatus.NEW);
    }
}
