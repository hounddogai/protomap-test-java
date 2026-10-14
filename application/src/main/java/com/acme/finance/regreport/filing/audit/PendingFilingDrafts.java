package com.acme.finance.regreport.filing.audit;

public final class PendingFilingDrafts {
    private PendingFilingDrafts() {}

    /** Starts a pending filing draft in status proposed. */
    public static PendingFilingDraft newPendingFilingDraft(String code, String label) {
        return new PendingFilingDraft(code, label, 0.0, 0, 0, "", 0.0, 0, "", PendingFilingDraftStatus.PROPOSED);
    }
}
