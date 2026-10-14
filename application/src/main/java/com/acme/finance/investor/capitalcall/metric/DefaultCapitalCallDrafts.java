package com.acme.finance.investor.capitalcall.metric;

public final class DefaultCapitalCallDrafts {
    private DefaultCapitalCallDrafts() {}

    /** Starts a default capital call draft in status draft. */
    public static DefaultCapitalCallDraft newDefaultCapitalCallDraft(String code, String name) {
        return new DefaultCapitalCallDraft(code, name, "", 0.0, 0, "", DefaultCapitalCallDraftStatus.DRAFT);
    }
}
