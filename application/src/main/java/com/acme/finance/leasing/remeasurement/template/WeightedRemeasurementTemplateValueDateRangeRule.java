package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementTemplateValueDateRangeRule(
        int min,
        int max) implements WeightedRemeasurementTemplateRule {
    @Override
    public List<String> check(WeightedRemeasurementTemplate item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
