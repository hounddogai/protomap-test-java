package com.acme.finance.closeops.consolidation.consolidationrule;

public final class ConsolidationDrafts {
    private ConsolidationDrafts() {}

    /** Starts a consolidation draft in status proposed. */
    public static ConsolidationDraft newConsolidationDraft(String code, String label) {
        return new ConsolidationDraft(code, label, 0.0, "", 0.0, "", false, "", ConsolidationDraftStatus.PROPOSED);
    }
}
