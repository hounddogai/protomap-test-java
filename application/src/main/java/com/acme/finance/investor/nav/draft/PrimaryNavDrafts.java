package com.acme.finance.investor.nav.draft;

public final class PrimaryNavDrafts {
    private PrimaryNavDrafts() {}

    /** Starts a primary nav draft in status created. */
    public static PrimaryNavDraft newPrimaryNavDraft(String code, String title) {
        return new PrimaryNavDraft(code, title, 0, 0, 0, false, "", false, 0, 0, PrimaryNavDraftStatus.CREATED);
    }
}
