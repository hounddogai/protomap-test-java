package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementRollupUpdatedAtRangeRule(int min, int max) implements LenientRemeasurementRollupRule {
    @Override
    public List<String> check(LenientRemeasurementRollup item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
