package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public final class WeightedValidationMetricRules {
    private WeightedValidationMetricRules() {}

    public static WeightedValidationMetricValidator defaultWeightedValidationMetricValidator() {
        return new WeightedValidationMetricValidator(
                new ArrayList<>(List.of(
                        new WeightedValidationMetricAllowedCodeRule(new ArrayList<>(List.of("global", "capped"))),
                        new WeightedValidationMetricNameLengthRule(1000),
                        new WeightedValidationMetricRequiredNameRule("weighted validation metric needs this field"))));
    }
}
