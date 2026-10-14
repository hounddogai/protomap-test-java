package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementBaselineCostRangeRule(
        double min,
        double max) implements WeightedRemeasurementBaselineRule {
    @Override
    public List<String> check(WeightedRemeasurementBaseline item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
