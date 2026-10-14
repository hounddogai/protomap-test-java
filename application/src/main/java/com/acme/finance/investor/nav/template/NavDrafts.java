package com.acme.finance.investor.nav.template;

public final class NavDrafts {
    private NavDrafts() {}

    /** Starts a nav draft in status idle. */
    public static NavDraft newNavDraft(String code, String label) {
        return new NavDraft(code, label, false, 0.0, 0.0, 0, "", 0, 0, 0, "", NavDraftStatus.IDLE);
    }
}
