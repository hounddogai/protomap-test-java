package com.acme.finance.regreport.validation.group;

public final class ValidationRules {
    private ValidationRules() {}

    /** Starts a validation rule in status new. */
    public static ValidationRule newValidationRule(String code, String name) {
        return new ValidationRule(code, name, "", "", "", 0, 0, "", 0, "", 0.0, ValidationRuleStatus.NEW);
    }
}
