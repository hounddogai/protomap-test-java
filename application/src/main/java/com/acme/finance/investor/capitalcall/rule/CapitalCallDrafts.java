package com.acme.finance.investor.capitalcall.rule;

public final class CapitalCallDrafts {
    private CapitalCallDrafts() {}

    /** Starts a capital call draft in status open. */
    public static CapitalCallDraft newCapitalCallDraft(String code, String name) {
        return new CapitalCallDraft(code, name, 0.0, "", 0, 0.0, "", CapitalCallDraftStatus.OPEN);
    }
}
