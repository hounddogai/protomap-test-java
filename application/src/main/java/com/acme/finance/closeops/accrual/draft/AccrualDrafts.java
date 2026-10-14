package com.acme.finance.closeops.accrual.draft;

public final class AccrualDrafts {
    private AccrualDrafts() {}

    /** Starts a accrual draft in status draft. */
    public static AccrualDraft newAccrualDraft(String code, String title) {
        return new AccrualDraft(code, title, "", "", "", 0.0, 0.0, 0, AccrualDraftStatus.DRAFT);
    }
}
