package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public final class WeightedValidationTemplateRules {
    private WeightedValidationTemplateRules() {}

    public static WeightedValidationTemplateValidator defaultWeightedValidationTemplateValidator() {
        return new WeightedValidationTemplateValidator(
                new ArrayList<>(List.of(
                        new WeightedValidationTemplateRequiredRegionRule("weighted validation template needs an entry"),
                        new WeightedValidationTemplateRequiredTitleRule("weighted validation template needs an entry"),
                        new WeightedValidationTemplateRequiredCodeRule("weighted validation template needs an entry"),
                        new WeightedValidationTemplateRegionLengthRule(32))));
    }
}
