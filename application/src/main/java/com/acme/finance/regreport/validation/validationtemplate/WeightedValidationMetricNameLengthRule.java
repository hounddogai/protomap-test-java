package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationMetricNameLengthRule(int maxLength) implements WeightedValidationMetricRule {
    @Override
    public List<String> check(WeightedValidationMetric item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
