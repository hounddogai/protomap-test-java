package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementMappingSequenceRangeRule(
        int min,
        int max) implements RollingRemeasurementMappingRule {
    @Override
    public List<String> check(RollingRemeasurementMapping item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
