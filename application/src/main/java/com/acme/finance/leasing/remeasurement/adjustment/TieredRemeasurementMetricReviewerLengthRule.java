package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementMetricReviewerLengthRule(int maxLength) implements TieredRemeasurementMetricRule {
    @Override
    public List<String> check(TieredRemeasurementMetric item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
