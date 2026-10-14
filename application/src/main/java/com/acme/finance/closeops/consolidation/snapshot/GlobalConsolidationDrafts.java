package com.acme.finance.closeops.consolidation.snapshot;

public final class GlobalConsolidationDrafts {
    private GlobalConsolidationDrafts() {}

    /** Starts a global consolidation draft in status planned. */
    public static GlobalConsolidationDraft newGlobalConsolidationDraft(String code, String title) {
        return new GlobalConsolidationDraft(
                code,
                title,
                false,
                0.0,
                false,
                "",
                0.0,
                0.0,
                GlobalConsolidationDraftStatus.PLANNED);
    }
}
