package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementBatchRequiredTitleRule(String message) implements WeightedRemeasurementBatchRule {
    @Override
    public List<String> check(WeightedRemeasurementBatch item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
