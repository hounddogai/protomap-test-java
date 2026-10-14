package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementTemplateLabelLengthRule(int maxLength) implements WeightedRemeasurementTemplateRule {
    @Override
    public List<String> check(WeightedRemeasurementTemplate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
