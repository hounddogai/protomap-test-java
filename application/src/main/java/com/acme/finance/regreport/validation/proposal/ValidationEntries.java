package com.acme.finance.regreport.validation.proposal;

public final class ValidationEntries {
    private ValidationEntries() {}

    /** Starts a validation entry in status draft. */
    public static ValidationEntry newValidationEntry(String code, String label) {
        return new ValidationEntry(code, label, 0.0, 0, "", "", 0.0, false, ValidationEntryStatus.DRAFT);
    }
}
