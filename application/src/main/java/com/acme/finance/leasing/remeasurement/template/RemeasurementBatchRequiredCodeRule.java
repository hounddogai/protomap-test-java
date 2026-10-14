package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementBatchRequiredCodeRule(String message) implements RemeasurementBatchRule {
    @Override
    public List<String> check(RemeasurementBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
