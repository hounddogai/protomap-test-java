package com.acme.finance.regreport.statutoryreturn.draft;

public final class StatutoryReturnDrafts {
    private StatutoryReturnDrafts() {}

    /** Starts a statutory return draft in status open. */
    public static StatutoryReturnDraft newStatutoryReturnDraft(String code, String label) {
        return new StatutoryReturnDraft(code, label, 0.0, 0, 0.0, StatutoryReturnDraftStatus.OPEN);
    }
}
