package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class ValidationMetricRules {
    private ValidationMetricRules() {}

    public static ValidationMetricValidator defaultValidationMetricValidator() {
        return new ValidationMetricValidator(
                new ArrayList<>(List.of(
                        new ValidationMetricRatioRangeRule(4.0, 3477.1),
                        new ValidationMetricRequiredTitleRule("validation metric needs an entry"),
                        new ValidationMetricRevisionRangeRule(16, 32))));
    }
}
