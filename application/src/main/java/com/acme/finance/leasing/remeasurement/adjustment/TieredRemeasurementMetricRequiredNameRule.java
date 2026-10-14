package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementMetricRequiredNameRule(String message) implements TieredRemeasurementMetricRule {
    @Override
    public List<String> check(TieredRemeasurementMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
