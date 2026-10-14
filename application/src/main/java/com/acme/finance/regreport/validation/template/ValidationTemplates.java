package com.acme.finance.regreport.validation.template;

public final class ValidationTemplates {
    private ValidationTemplates() {}

    /** Starts a validation template in status proposed. */
    public static ValidationTemplate newValidationTemplate(String code, String name) {
        return new ValidationTemplate(
                code,
                name,
                false,
                "",
                0,
                0,
                "",
                0.0,
                0,
                0.0,
                "",
                ValidationTemplateStatus.PROPOSED);
    }
}
