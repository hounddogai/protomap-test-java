package com.acme.finance.regreport.validation.mapping;

public final class ValidationEstimates {
    private ValidationEstimates() {}

    /** Starts a validation estimate in status proposed. */
    public static ValidationEstimate newValidationEstimate(String code, String name) {
        return new ValidationEstimate(code, name, false, 0.0, false, 0.0, ValidationEstimateStatus.PROPOSED);
    }
}
