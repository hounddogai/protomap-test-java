package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementRollupBudgetRangeRule(
        double min,
        double max) implements LenientRemeasurementRollupRule {
    @Override
    public List<String> check(LenientRemeasurementRollup item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
