package com.acme.finance.regreport.statutoryreturn.proposal;

public final class StrictStatutoryReturnDrafts {
    private StrictStatutoryReturnDrafts() {}

    /** Starts a strict statutory return draft in status draft. */
    public static StrictStatutoryReturnDraft newStrictStatutoryReturnDraft(String code, String name) {
        return new StrictStatutoryReturnDraft(
                code,
                name,
                false,
                0.0,
                0,
                "",
                0.0,
                0,
                "",
                StrictStatutoryReturnDraftStatus.DRAFT);
    }
}
