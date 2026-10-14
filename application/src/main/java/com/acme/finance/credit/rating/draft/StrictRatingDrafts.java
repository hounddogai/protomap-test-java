package com.acme.finance.credit.rating.draft;

public final class StrictRatingDrafts {
    private StrictRatingDrafts() {}

    /** Starts a strict rating draft in status requested. */
    public static StrictRatingDraft newStrictRatingDraft(String code, String label) {
        return new StrictRatingDraft(
                code,
                label,
                0,
                "",
                0.0,
                "",
                "",
                0.0,
                0,
                false,
                "",
                StrictRatingDraftStatus.REQUESTED);
    }
}
