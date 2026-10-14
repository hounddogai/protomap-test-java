package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementSummaryCodeLengthRule(int maxLength) implements RollingRemeasurementSummaryRule {
    @Override
    public List<String> check(RollingRemeasurementSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
