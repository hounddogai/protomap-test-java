package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryValidationMetricNameLengthRule(int maxLength) implements PrimaryValidationMetricRule {
    @Override
    public List<String> check(PrimaryValidationMetric item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
