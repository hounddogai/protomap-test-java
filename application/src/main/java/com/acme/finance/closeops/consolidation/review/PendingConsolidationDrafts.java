package com.acme.finance.closeops.consolidation.review;

public final class PendingConsolidationDrafts {
    private PendingConsolidationDrafts() {}

    /** Starts a pending consolidation draft in status created. */
    public static PendingConsolidationDraft newPendingConsolidationDraft(String code, String label) {
        return new PendingConsolidationDraft(code, label, 0, 0.0, 0.0, 0, 0, PendingConsolidationDraftStatus.CREATED);
    }
}
