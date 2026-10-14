package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementBatchRequiredNameRule(String message) implements RemeasurementBatchRule {
    @Override
    public List<String> check(RemeasurementBatch item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
