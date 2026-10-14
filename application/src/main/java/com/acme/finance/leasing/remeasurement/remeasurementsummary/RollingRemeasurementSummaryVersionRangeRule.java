package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementSummaryVersionRangeRule(int min, int max) implements RollingRemeasurementSummaryRule {
    @Override
    public List<String> check(RollingRemeasurementSummary item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
