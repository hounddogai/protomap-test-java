package com.acme.finance.regreport.validation.policy;

public final class ValidationPolicies {
    private ValidationPolicies() {}

    /** Starts a validation policy in status proposed. */
    public static ValidationPolicy newValidationPolicy(String code, String label) {
        return new ValidationPolicy(code, label, "", "", 0, 0.0, 0, "", false, ValidationPolicyStatus.PROPOSED);
    }
}
