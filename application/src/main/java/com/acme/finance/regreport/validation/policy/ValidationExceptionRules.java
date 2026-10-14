package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public final class ValidationExceptionRules {
    private ValidationExceptionRules() {}

    public static ValidationExceptionValidator defaultValidationExceptionValidator() {
        return new ValidationExceptionValidator(
                new ArrayList<>(List.of(
                        new ValidationExceptionTagsLimitRule(255, new ArrayList<>(List.of("capped"))),
                        new ValidationExceptionRequiredCodeRule("validation exception needs this field"),
                        new ValidationExceptionLabelLengthRule(1000),
                        new ValidationExceptionAllowedFiscalPeriodRule(new ArrayList<>()),
                        new ValidationExceptionCodePrefixRule("OPS"))));
    }
}
