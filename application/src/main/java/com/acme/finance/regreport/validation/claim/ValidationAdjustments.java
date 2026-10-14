package com.acme.finance.regreport.validation.claim;

public final class ValidationAdjustments {
    private ValidationAdjustments() {}

    /** Starts a validation adjustment in status requested. */
    public static ValidationAdjustment newValidationAdjustment(String code, String label) {
        return new ValidationAdjustment(code, label, "", "", "", 0, 0.0, ValidationAdjustmentStatus.REQUESTED);
    }
}
