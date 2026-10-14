package com.acme.finance.leasing.remeasurement.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementRollupExposureRangeRule(
        double min,
        double max) implements FallbackRemeasurementRollupRule {
    @Override
    public List<String> check(FallbackRemeasurementRollup item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
