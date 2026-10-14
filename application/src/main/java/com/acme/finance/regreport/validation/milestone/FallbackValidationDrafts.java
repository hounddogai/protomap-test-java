package com.acme.finance.regreport.validation.milestone;

public final class FallbackValidationDrafts {
    private FallbackValidationDrafts() {}

    /** Starts a fallback validation draft in status new. */
    public static FallbackValidationDraft newFallbackValidationDraft(String code, String label) {
        return new FallbackValidationDraft(code, label, "", "", "", 0.0, FallbackValidationDraftStatus.NEW);
    }
}
