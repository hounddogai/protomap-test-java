package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementMetricQuantityRangeRule(int min, int max) implements TieredRemeasurementMetricRule {
    @Override
    public List<String> check(TieredRemeasurementMetric item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
