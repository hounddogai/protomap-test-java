package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public final class ValidationVarianceRules {
    private ValidationVarianceRules() {}

    public static ValidationVarianceValidator defaultValidationVarianceValidator() {
        return new ValidationVarianceValidator(
                new ArrayList<>(List.of(
                        new ValidationVarianceLabelLengthRule(255),
                        new ValidationVarianceFxRateRangeRule(7.1, 59.0),
                        new ValidationVarianceRequiredSummaryRule("validation variance needs this field"),
                        new ValidationVarianceVersionRangeRule(64, 64),
                        new ValidationVarianceRequiredCodeRule("validation variance needs this field"),
                        new ValidationVarianceCodePrefixRule("X"))));
    }
}
