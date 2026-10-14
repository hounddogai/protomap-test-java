package com.acme.finance.regreport.statutoryreturn.returndraft;

public final class AdaptiveStatutoryReturnDrafts {
    private AdaptiveStatutoryReturnDrafts() {}

    /** Starts a adaptive statutory return draft in status created. */
    public static AdaptiveStatutoryReturnDraft newAdaptiveStatutoryReturnDraft(String code, String label) {
        return new AdaptiveStatutoryReturnDraft(
                code,
                label,
                "",
                "",
                0,
                0,
                "",
                0,
                0.0,
                AdaptiveStatutoryReturnDraftStatus.CREATED);
    }
}
