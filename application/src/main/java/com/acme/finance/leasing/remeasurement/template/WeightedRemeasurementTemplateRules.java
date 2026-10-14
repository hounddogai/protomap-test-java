package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRemeasurementTemplateRules {
    private WeightedRemeasurementTemplateRules() {}

    public static WeightedRemeasurementTemplateValidator defaultWeightedRemeasurementTemplateValidator() {
        return new WeightedRemeasurementTemplateValidator(
                new ArrayList<>(List.of(
                        new WeightedRemeasurementTemplateValueDateRangeRule(120, 3600),
                        new WeightedRemeasurementTemplateRevisionRangeRule(64, 255),
                        new WeightedRemeasurementTemplateLabelLengthRule(16),
                        new WeightedRemeasurementTemplateCodeLengthRule(64),
                        new WeightedRemeasurementTemplateRequiredLocaleRule("weighted remeasurement template needs this field"))));
    }
}
