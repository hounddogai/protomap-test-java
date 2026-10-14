package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementBaselineRequiredCategoryRule(
        String message) implements WeightedRemeasurementBaselineRule {
    @Override
    public List<String> check(WeightedRemeasurementBaseline item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
