package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationSnapshotFloorValueRangeRule(
        double min,
        double max) implements PerformanceObligationSnapshotRule {
    @Override
    public List<String> check(PerformanceObligationSnapshot item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
