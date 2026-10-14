package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementCheckpointRequiredLabelRule(
        String message) implements CappedRemeasurementCheckpointRule {
    @Override
    public List<String> check(CappedRemeasurementCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
