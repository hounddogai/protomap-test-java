package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record TieredRemeasurementMetricCodeLengthRule(int maxLength) implements TieredRemeasurementMetricRule {
    @Override
    public List<String> check(TieredRemeasurementMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
