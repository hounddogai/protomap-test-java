package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public final class ReconciliationAdjustments {
    private ReconciliationAdjustments() {}

    /** Starts a reconciliation adjustment in status new. */
    public static ReconciliationAdjustment newReconciliationAdjustment(String code, String title) {
        return new ReconciliationAdjustment(code, title, 0.0, "", "", 0, "", ReconciliationAdjustmentStatus.NEW);
    }
}
