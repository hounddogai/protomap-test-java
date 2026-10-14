package com.acme.finance.regreport.filing.score;

public final class FilingDrafts {
    private FilingDrafts() {}

    /** Starts a filing draft in status planned. */
    public static FilingDraft newFilingDraft(String code, String title) {
        return new FilingDraft(code, title, "", 0.0, 0.0, "", 0, 0, 0, 0.0, FilingDraftStatus.PLANNED);
    }
}
