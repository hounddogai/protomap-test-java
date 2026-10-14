package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementSnapshotTenorDaysRangeRule(
        int min,
        int max) implements FallbackRemeasurementSnapshotRule {
    @Override
    public List<String> check(FallbackRemeasurementSnapshot item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
