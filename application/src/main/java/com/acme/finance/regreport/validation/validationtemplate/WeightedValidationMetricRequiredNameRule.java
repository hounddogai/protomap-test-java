package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationMetricRequiredNameRule(String message) implements WeightedValidationMetricRule {
    @Override
    public List<String> check(WeightedValidationMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
