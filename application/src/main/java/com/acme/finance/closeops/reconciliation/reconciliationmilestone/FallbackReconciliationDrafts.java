package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public final class FallbackReconciliationDrafts {
    private FallbackReconciliationDrafts() {}

    /** Starts a fallback reconciliation draft in status open. */
    public static FallbackReconciliationDraft newFallbackReconciliationDraft(String code, String label) {
        return new FallbackReconciliationDraft(code, label, 0, "", 0.0, 0.0, FallbackReconciliationDraftStatus.OPEN);
    }
}
