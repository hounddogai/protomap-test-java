package com.acme.finance.regreport.validation.target;

public final class ValidationVariances {
    private ValidationVariances() {}

    /** Starts a validation variance in status new. */
    public static ValidationVariance newValidationVariance(String code, String label) {
        return new ValidationVariance(code, label, 0.0, "", 0, 0, 0.0, 0, 0, ValidationVarianceStatus.NEW);
    }
}
