package com.acme.finance.regreport.validation.target;

public final class ValidationDrafts {
    private ValidationDrafts() {}

    /** Starts a validation draft in status idle. */
    public static ValidationDraft newValidationDraft(String code, String name) {
        return new ValidationDraft(code, name, "", 0, 0.0, "", 0, 0.0, "", 0, 0.0, ValidationDraftStatus.IDLE);
    }
}
