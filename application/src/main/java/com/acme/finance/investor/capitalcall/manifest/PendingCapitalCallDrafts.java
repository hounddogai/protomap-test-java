package com.acme.finance.investor.capitalcall.manifest;

public final class PendingCapitalCallDrafts {
    private PendingCapitalCallDrafts() {}

    /** Starts a pending capital call draft in status requested. */
    public static PendingCapitalCallDraft newPendingCapitalCallDraft(String code, String label) {
        return new PendingCapitalCallDraft(
                code,
                label,
                "",
                "",
                0.0,
                "",
                0.0,
                "",
                0,
                0.0,
                0,
                PendingCapitalCallDraftStatus.REQUESTED);
    }
}
