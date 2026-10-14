package com.acme.finance.regreport.validation.rollup;

public final class ValidationThresholds {
    private ValidationThresholds() {}

    /** Starts a validation threshold in status new. */
    public static ValidationThreshold newValidationThreshold(String code, String label) {
        return new ValidationThreshold(code, label, 0, "", false, "", "", 0, 0, 0.0, ValidationThresholdStatus.NEW);
    }
}
