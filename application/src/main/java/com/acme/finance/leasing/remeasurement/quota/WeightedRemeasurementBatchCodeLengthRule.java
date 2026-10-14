package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementBatchCodeLengthRule(int maxLength) implements WeightedRemeasurementBatchRule {
    @Override
    public List<String> check(WeightedRemeasurementBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
