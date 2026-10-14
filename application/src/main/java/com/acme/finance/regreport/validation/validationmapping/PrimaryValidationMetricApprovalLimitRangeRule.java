package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryValidationMetricApprovalLimitRangeRule(
        double min,
        double max) implements PrimaryValidationMetricRule {
    @Override
    public List<String> check(PrimaryValidationMetric item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
