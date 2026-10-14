package com.acme.finance.closeops.elimination.eliminationdraft;

public final class CappedEliminationDrafts {
    private CappedEliminationDrafts() {}

    /** Starts a capped elimination draft in status requested. */
    public static CappedEliminationDraft newCappedEliminationDraft(String code, String title) {
        return new CappedEliminationDraft(code, title, "", 0.0, 0.0, "", 0.0, CappedEliminationDraftStatus.REQUESTED);
    }
}
