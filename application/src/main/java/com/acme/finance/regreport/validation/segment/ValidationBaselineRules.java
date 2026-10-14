package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.List;

public final class ValidationBaselineRules {
    private ValidationBaselineRules() {}

    public static ValidationBaselineValidator defaultValidationBaselineValidator() {
        return new ValidationBaselineValidator(
                new ArrayList<>(List.of(
                        new ValidationBaselineCodePrefixRule("X"),
                        new ValidationBaselineLabelLengthRule(86400),
                        new ValidationBaselineChecksumLengthRule(255))));
    }
}
