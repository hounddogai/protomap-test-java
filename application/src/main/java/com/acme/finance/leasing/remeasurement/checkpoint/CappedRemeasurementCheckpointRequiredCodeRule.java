package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementCheckpointRequiredCodeRule(
        String message) implements CappedRemeasurementCheckpointRule {
    @Override
    public List<String> check(CappedRemeasurementCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
