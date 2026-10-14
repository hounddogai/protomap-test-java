package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public final class WeightedTemplateBaselineRules {
    private WeightedTemplateBaselineRules() {}

    public static WeightedTemplateBaselineValidator defaultWeightedTemplateBaselineValidator() {
        return new WeightedTemplateBaselineValidator(
                new ArrayList<>(List.of(
                        new WeightedTemplateBaselineLocaleLengthRule(16),
                        new WeightedTemplateBaselineRequiredLabelRule("weighted template baseline needs a value"),
                        new WeightedTemplateBaselineCreatedAtRangeRule(1000, 3600))));
    }
}
