package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public final class ValidationPreferenceRules {
    private ValidationPreferenceRules() {}

    public static ValidationPreferenceValidator defaultValidationPreferenceValidator() {
        return new ValidationPreferenceValidator(
                new ArrayList<>(List.of(
                        new ValidationPreferenceLabelLengthRule(64),
                        new ValidationPreferenceInterestRateRangeRule(7.4, 3512.2),
                        new ValidationPreferenceCodeLengthRule(255),
                        new ValidationPreferenceAllowedCodeRule(new ArrayList<>()),
                        new ValidationPreferenceRequiredLabelRule("validation preference needs this field"),
                        new ValidationPreferenceChecksumLengthRule(32))));
    }
}
