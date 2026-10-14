package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementTemplateCodeLengthRule(int maxLength) implements WeightedRemeasurementTemplateRule {
    @Override
    public List<String> check(WeightedRemeasurementTemplate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
