package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementBaselineCategoryLengthRule(
        int maxLength) implements WeightedRemeasurementBaselineRule {
    @Override
    public List<String> check(WeightedRemeasurementBaseline item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
