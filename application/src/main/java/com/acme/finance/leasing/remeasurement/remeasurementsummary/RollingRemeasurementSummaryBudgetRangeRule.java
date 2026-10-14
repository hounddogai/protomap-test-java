package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementSummaryBudgetRangeRule(
        double min,
        double max) implements RollingRemeasurementSummaryRule {
    @Override
    public List<String> check(RollingRemeasurementSummary item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
