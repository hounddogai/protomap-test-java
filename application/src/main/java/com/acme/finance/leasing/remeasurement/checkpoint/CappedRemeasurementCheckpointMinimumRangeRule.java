package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementCheckpointMinimumRangeRule(
        double min,
        double max) implements CappedRemeasurementCheckpointRule {
    @Override
    public List<String> check(CappedRemeasurementCheckpoint item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
