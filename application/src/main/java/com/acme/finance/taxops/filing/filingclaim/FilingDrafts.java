package com.acme.finance.taxops.filing.filingclaim;

public final class FilingDrafts {
    private FilingDrafts() {}

    /** Starts a filing draft in status draft. */
    public static FilingDraft newFilingDraft(String code, String label) {
        return new FilingDraft(code, label, "", 0, "", 0.0, false, FilingDraftStatus.DRAFT);
    }
}
