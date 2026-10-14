package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementTemplateRevisionRangeRule(
        int min,
        int max) implements WeightedRemeasurementTemplateRule {
    @Override
    public List<String> check(WeightedRemeasurementTemplate item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
