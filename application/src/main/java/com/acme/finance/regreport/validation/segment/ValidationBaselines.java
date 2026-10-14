package com.acme.finance.regreport.validation.segment;

public final class ValidationBaselines {
    private ValidationBaselines() {}

    /** Starts a validation baseline in status draft. */
    public static ValidationBaseline newValidationBaseline(String code, String label) {
        return new ValidationBaseline(code, label, "", "", 0.0, ValidationBaselineStatus.DRAFT);
    }
}
