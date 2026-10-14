package com.acme.finance.closeops.consolidation.consolidationrule;

public final class PrimaryConsolidationDrafts {
    private PrimaryConsolidationDrafts() {}

    /** Starts a primary consolidation draft in status idle. */
    public static PrimaryConsolidationDraft newPrimaryConsolidationDraft(String code, String label) {
        return new PrimaryConsolidationDraft(code, label, "", 0, "", 0, "", "", PrimaryConsolidationDraftStatus.IDLE);
    }
}
