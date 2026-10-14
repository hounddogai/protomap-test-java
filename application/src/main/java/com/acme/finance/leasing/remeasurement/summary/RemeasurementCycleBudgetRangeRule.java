package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementCycleBudgetRangeRule(double min, double max) implements RemeasurementCycleRule {
    @Override
    public List<String> check(RemeasurementCycle item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
