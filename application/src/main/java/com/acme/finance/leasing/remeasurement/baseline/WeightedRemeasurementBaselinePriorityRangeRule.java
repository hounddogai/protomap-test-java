package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementBaselinePriorityRangeRule(
        int min,
        int max) implements WeightedRemeasurementBaselineRule {
    @Override
    public List<String> check(WeightedRemeasurementBaseline item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
