package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementCheckpointLabelLengthRule(int maxLength) implements CappedRemeasurementCheckpointRule {
    @Override
    public List<String> check(CappedRemeasurementCheckpoint item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
